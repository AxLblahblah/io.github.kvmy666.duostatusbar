package io.github.kvmy666.duostatusbar.hook

import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Paint
import android.graphics.Path
import android.graphics.PorterDuff
import android.graphics.PorterDuffXfermode
import android.graphics.RectF
import kotlin.math.min
import kotlin.math.roundToInt

/**
 * The one vector implementation of the iOS status bar glyphs.
 *
 * Both runtime consumers call [draw]: [IosCanvasView] paints it into a normal view, and
 * [IosGlyphDrawable] paints it into a [android.graphics.drawable.Drawable] that replaces the stock
 * drawable in place, so a change to one consumer cannot drift from the other
 * (`IosDrawableParityTest`).
 *
 * Every glyph is laid out in artboard units and fitted with `min(w/W, h/H)`, centred, exactly like
 * Rive's `Fit.CONTAIN` + `Alignment.CENTER` and like the old [IosCanvasView] drawing.
 *
 * The Wi-Fi and cellular glyph BODIES are the Android 17 status-bar icons ([Android17Glyphs],
 * extracted directly from the android17-release SettingsLib vectors: the newStatusBarIcons wifi set
 * ic_wifi_0..3 and the ic_mobile_*_4_bar vectors behind SignalDrawable). Each icon's design ink box is
 * fitted CONTAIN-centred into the [IosGeometry.inkBox] the iOS layout promises, so every downstream
 * ink-box placement (including the v3 block rows) keeps landing on the drawn ink. The battery keeps
 * the iOS seat and state model but takes the Android body shape: a small-corner-radius rounded rect
 * and a plain rounded nub instead of the stadium body and half-capsule.
 *
 * Dual SIM has two artboards besides the full block: when a per-slot row draws only the compressed
 * data bars or only the other SIM's indicator, the renderer uses the row artboard added to
 * [IosGeometry.Cell] so the row fills its stock slot. The full artboard remains the design source for
 * the stacked `BOTH` block; the other SIM's row renders as a second Android bars icon.
 */
internal object IosGlyphRenderer {

    /** The artboard width for [kind] in the state described by [visual]. */
    fun artboardWidth(kind: IosIconKind, visual: IosVisual): Float = when (kind) {
        IosIconKind.BATTERY -> IosGeometry.Battery.ARTBOARD_W
        IosIconKind.WIFI -> {
            val slot = visual.wifiSlot
            if (slot is IosWifiSlot.DataType) {
                IosGeometry.DataLabel.artboardWidth(slot.label)
                    ?: IosGeometry.Wifi.ARTBOARD_W
            } else {
                IosGeometry.Wifi.ARTBOARD_W
            }
        }
        IosIconKind.CELL -> when {
            visual.cellMode == IosCellMode.SINGLE -> IosGeometry.Cell.ARTBOARD_W
            visual.cellRole == IosCellRole.BOTH -> IosGeometry.Cell.ARTBOARD_W
            else -> IosGeometry.Cell.ROW_ARTBOARD_W
        }
    }

    /** The artboard height for [kind] in the state described by [visual]. */
    fun artboardHeight(kind: IosIconKind, visual: IosVisual): Float = when (kind) {
        IosIconKind.BATTERY -> IosGeometry.Battery.ARTBOARD_H
        IosIconKind.WIFI -> IosGeometry.Wifi.ARTBOARD_H
        IosIconKind.CELL -> when {
            visual.cellMode == IosCellMode.SINGLE -> IosGeometry.Cell.ARTBOARD_H
            visual.cellRole == IosCellRole.BOTH -> IosGeometry.Cell.ARTBOARD_H
            visual.cellRole == IosCellRole.DATA -> IosGeometry.Cell.DATA_ROW_ARTBOARD_H
            else -> IosGeometry.Cell.OTHER_ROW_ARTBOARD_H
        }
    }

    /**
     * Draws [kind] into the `width` x `height` box, scaled with `min(w/W, h/H)` and centred.
     *
     * [alpha] multiplies every drawn colour's own alpha. [overrideTint] replaces the dynamic tint for
     * the battery NORMAL fill, the neutral remainder/cap, Wi-Fi and cellular; the fixed battery state
     * colours (LOW red, SAVER yellow, CHARGING green, PLUGGED_NOT_CHARGING grey) always stay
     * [IosVisual.batteryFillColor]. The percentage digits are solid white for LOW, CHARGING and
     * CHARGING_SAVER (ref: dark charging digits are solid white, not a hole, `.pm/out-r11/measurements.md`
     * §3) and a true knockout (no tint colour) for every other state. The charging bolt is white per
     * ref 3, independent of the tint.
     * A hidden visual, a zero/negative box or a non-positive scale draws nothing.
     */
    fun draw(
        canvas: Canvas,
        kind: IosIconKind,
        visual: IosVisual,
        width: Int,
        height: Int,
        alpha: Float = 1f,
        overrideTint: Int? = null
    ) {
        if (!visual.visible || width <= 0 || height <= 0) return

        val artboardW = artboardWidth(kind, visual)
        val artboardH = artboardHeight(kind, visual)
        val scale = min(width / artboardW, height / artboardH)
        if (scale <= 0f) return

        val dx = (width - artboardW * scale) / 2f
        val dy = (height - artboardH * scale) / 2f

        // Sanitise here so both consumers are safe: non-finite components fall back to identity, and
        // a non-positive scale draws nothing. A NaN/infinite visual must never reach Canvas.
        val rawUser = visual.userTransform
        val user = IosUserTransform(
            dxPx = if (rawUser.dxPx.isFinite()) rawUser.dxPx else 0f,
            scale = if (rawUser.scale.isFinite()) rawUser.scale else 1f
        )
        if (user.scale <= 0f) return

        val saved = canvas.save()
        try {
            // No self-clip: a user-scaled/offset glyph may legitimately overflow this draw box. The
            // host owns the room (ancestor unclip + an overlay canvas sized to the transformed box),
            // so identity still draws exactly the old pixels and non-identity ink is not cropped.
            canvas.translate(dx, dy)
            canvas.scale(scale, scale)
            // User transform, applied once here after the CONTAIN fit so identity is byte-for-byte
            // the old draw. The scale is centred on the artboard; dxPx is a device-pixel shift, so
            // divide by both the fit scale and the user scale to keep the shift in device pixels
            // (independent of the fit and of the user scale).
            if (user.scale != 1f) {
                canvas.scale(user.scale, user.scale, artboardW / 2f, artboardH / 2f)
            }
            if (user.dxPx != 0f) {
                canvas.translate(user.dxPx / (scale * user.scale), 0f)
            }
            when (kind) {
                IosIconKind.BATTERY -> drawBattery(canvas, visual, alpha, overrideTint)
                IosIconKind.WIFI -> drawWifi(canvas, visual, alpha, overrideTint)
                IosIconKind.CELL -> drawCell(canvas, visual, alpha, overrideTint)
            }
        } finally {
            canvas.restoreToCount(saved)
        }
    }

    // ------------------------------------------------------------------------------- battery

    /** Android 17 battery shape: a small-radius body and a plain rounded nub. */
    private const val A17_BODY_RADIUS = 9f
    private const val A17_CAP_H = 50f
    private const val A17_CAP_RADIUS = 2f

    private fun drawBattery(canvas: Canvas, v: IosVisual, alpha: Float, overrideTint: Int?) {
        val fill = Paint(Paint.ANTI_ALIAS_FLAG).apply { style = Paint.Style.FILL }
        val b = IosGeometry.Battery
        val body = RectF(b.BODY_LEFT, b.BODY_TOP, b.BODY_LEFT + b.BODY_W, b.BODY_TOP + b.BODY_H)

        // The dynamic fill is the tint for NORMAL; every fixed state colour is kept as-is.
        val bodyFill = if (v.batteryState == IosBatteryState.NORMAL) {
            overrideTint ?: v.batteryFillColor
        } else {
            v.batteryFillColor
        }
        val tint = overrideTint ?: v.tint

        // R11 colour rule (`.pm/out-r11/measurements.md` §4): the remainder/nub is the tint at a
        // state-aware alpha — LOW and CHARGING measure 0.30, every other state keeps the R9 ink rule
        // (dark ink 0.30, light ink 0.50). The nub uses the same factor below.
        val remainderAlpha = IosGeometry.remainderAlpha(tint, v.batteryState)

        // R6 item 6 / R9 / R11: `percentInside` is a TRUE knockout in NORMAL and SAVER. LOW (red
        // critical), CHARGING (green) and CHARGING_SAVER (yellow) draw SOLID WHITE digits instead: the
        // dark charging reference measures a solid white core (244,255,242), not a hole
        // (`.pm/out-r11/measurements.md` §3). A CLEAR stroke must be drawn into an isolated layer,
        // otherwise it would erase glyphs already drawn beside the battery.
        val solidDigits = v.percentInside && when (v.batteryState) {
            IosBatteryState.LOW,
            IosBatteryState.CHARGING,
            IosBatteryState.CHARGING_SAVER -> true
            else -> false
        }
        val knockout = v.percentInside && !solidDigits
        val layer = if (knockout) canvas.saveLayer(null, null) else -1
        try {
            // Uncharged remainder: one rounded body at the luminance alpha. It is NEUTRAL ink (the
            // bar tint), not the fixed state colour. The corner radius is the Android 17 one, not
            // the iOS stadium radius.
            val remainder = Path().apply {
                addRoundRect(body, A17_BODY_RADIUS, A17_BODY_RADIUS, Path.Direction.CW)
            }
            fill.color = withAlpha(tint, remainderAlpha, alpha)
            canvas.drawPath(remainder, fill)

            // Charged part: clipped by the body, so the left corners stay round and the split is
            // straight. Opaque and flush left-to-right (R9).
            canvas.save()
            canvas.clipPath(remainder)
            fill.color = withAlpha(bodyFill, 1f, alpha)
            canvas.drawRect(
                b.BODY_LEFT,
                b.BODY_TOP,
                b.BODY_LEFT + b.fillWidth(v.batteryLevel),
                b.BODY_TOP + b.BODY_H,
                fill
            )
            canvas.restore()

            // Separate rounded-rect nub, same neutral ink as the remainder; full ink at 100 %. It
            // keeps the iOS nub's seat ([CAP_LEFT], [IosGeometry.Battery.CAP_H] centre) but takes
            // the Android 17 proportions.
            val nubTop = b.CAP_TOP + (b.CAP_H - A17_CAP_H) / 2f
            val nubFactor = if (v.batteryLevel >= 1f) 1f else remainderAlpha
            fill.color = withAlpha(tint, nubFactor, alpha)
            canvas.drawRoundRect(
                b.CAP_LEFT,
                nubTop,
                b.CAP_LEFT + b.CAP_W,
                nubTop + A17_CAP_H,
                A17_CAP_RADIUS,
                A17_CAP_RADIUS,
                fill
            )

            if (v.percentInside) {
                // LOW/CHARGING/CHARGING_SAVER: solid white digits. NORMAL/SAVER/PLUGGED_NOT_CHARGING:
                // CLEAR stroke holes.
                drawPercentInside(canvas, v, solid = solidDigits, alpha = alpha)
            } else if (v.boltOpacity > 0f) {
                // R9: no digits -> a solid system-ink bolt (~67 x 92), centred, no outline.
                fill.color = withAlpha(tint, v.boltOpacity, alpha)
                canvas.drawPath(IosDigits.largeBoltPath(), fill)
            }
        } finally {
            if (knockout) canvas.restoreToCount(layer)
        }
    }

    /**
     * Draws the percentage digits as traced filled even-odd contours, plus the optional inline bolt.
     *
     * [solid] is the R11 solid-digit rule for LOW, CHARGING and CHARGING_SAVER: solid white digits and,
     * when present, the inline bolt is solid white too (no layer). Otherwise the digit ink band and the
     * inline bolt are CLEAR fills so the real background shows through; glyph counters stay body ink
     * because they are holes of the even-odd path, not cleared areas. The digits shift left to make
     * room for the 40 x 59 bolt at the measured 5-unit gap.
     */
    private fun drawPercentInside(canvas: Canvas, v: IosVisual, solid: Boolean, alpha: Float) {
        val b = IosGeometry.Battery
        val pct = (v.batteryLevel * 100f).roundToInt().coerceIn(0, 100)
        val text = pct.toString()
        val centreX = b.BODY_LEFT + b.BODY_W / 2f
        val centreY = b.BODY_TOP + b.BODY_H / 2f
        val textTop = centreY - IosDigits.CAP_HEIGHT / 2f
        val hasBolt = v.boltOpacity > 0f
        val textWidth = IosDigits.textInkWidth(text)
        val group = IosDigits.groupWidth(text, withBolt = hasBolt)
        val left = centreX - group / 2f

        // ONE even-odd filled path for the whole percentage: a glyph is placed at its pen and the
        // pen walks the measured ink-left advance.
        val digits = Path().apply {
            fillType = Path.FillType.EVEN_ODD
            var pen = left
            for (ch in text) {
                val glyph = IosDigits.glyph(ch)
                addPath(IosDigits.buildPath(glyph, pen, textTop))
                pen += glyph.advance
            }
        }

        val fill = Paint(Paint.ANTI_ALIAS_FLAG).apply { style = Paint.Style.FILL }
        if (solid) {
            fill.color = withAlpha(Color.WHITE, 1f, alpha)
            canvas.drawPath(digits, fill)
            if (hasBolt) {
                // LOW/CHARGING/CHARGING_SAVER keep the inline bolt too, as solid white at the same
                // measured seat (the dark charging reference measures a solid white bolt).
                val boltX = left + textWidth + IosDigits.INLINE_BOLT_GAP + IosDigits.INLINE_BOLT_W / 2f
                val white = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                    style = Paint.Style.FILL
                    color = withAlpha(Color.WHITE, 1f, alpha)
                }
                canvas.drawPath(IosDigits.inlineBoltPath(boltX, centreY), white)
            }
            return
        }

        fill.xfermode = PorterDuffXfermode(PorterDuff.Mode.CLEAR)
        canvas.drawPath(digits, fill)
        if (hasBolt) {
            val boltX = left + textWidth + IosDigits.INLINE_BOLT_GAP + IosDigits.INLINE_BOLT_W / 2f
            val clear = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                style = Paint.Style.FILL
                xfermode = PorterDuffXfermode(PorterDuff.Mode.CLEAR)
            }
            canvas.drawPath(IosDigits.inlineBoltPath(boltX, centreY), clear)
        }
    }

    // ----------------------------------------------------------------------------------- wifi

    private fun drawWifi(canvas: Canvas, v: IosVisual, alpha: Float, overrideTint: Int?) {
        when (val slot = v.wifiSlot) {
            // NONE: the host wins the slot for something else; draw no glyph at all.
            IosWifiSlot.None -> return
            is IosWifiSlot.DataType -> {
                // An unsupported label draws nothing: never silently fall back to Wi-Fi ink.
                if (IosGeometry.DataLabel.supports(slot.label)) {
                    drawDataLabel(canvas, slot.label, alpha, overrideTint ?: v.tint)
                }
                return
            }
            IosWifiSlot.Wifi -> Unit
        }

        // The A17 wifi set has four drawn levels (ic_wifi_0..3): the module's 0..3 maps 1:1.
        val level = v.wifiLevel.roundToInt().coerceIn(0, 3)
        val target = IosGeometry.inkBox(IosIconKind.WIFI, v)
        // Each WifiShape is one source <path> element (middle arc, outer arc, dot) and is filled on
        // its own with the element's own fill alpha (0.45 marks the dim arcs), exactly as the
        // VectorDrawable stacks them.
        for (shape in Android17Glyphs.WIFI[level]) {
            drawContours(
                canvas,
                shape.contours,
                design = RectF(
                    Android17Glyphs.WIFI_INK_LEFT,
                    Android17Glyphs.WIFI_INK_TOP,
                    Android17Glyphs.WIFI_INK_RIGHT,
                    Android17Glyphs.WIFI_INK_BOTTOM
                ),
                target = RectF(target.left, target.top, target.right, target.bottom),
                colour = withAlpha(overrideTint ?: v.tint, shape.alpha, alpha)
            )
        }
    }

    /**
     * Draws a data-type label ("LTE", "4G", ...) in the Wi-Fi artboard: every character is the
     * measured R10 [IosLabelGlyphs] set of closed cubic contours, drawn as one
     * [Path.FillType.EVEN_ODD] filled path at its pen. The ink-left pen starts at
     * [IosGeometry.Wifi.ARTBOARD_MARGIN] and advances by each measured advance; the cap box top is
     * [IosGeometry.DataLabel.TOP]. There is no font, no bitmap and no stroke. An unsupported label
     * is not drawn here (the dispatch in [drawWifi] checks [IosGeometry.DataLabel.supports] first).
     */
    private fun drawDataLabel(canvas: Canvas, label: String, alpha: Float, tint: Int) {
        val d = IosGeometry.DataLabel
        val fill = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.FILL
            color = withAlpha(tint, 1f, alpha)
        }
        var pen = IosGeometry.Wifi.ARTBOARD_MARGIN
        for (ch in label) {
            val glyph = IosLabelGlyphs.glyph(ch) ?: continue
            canvas.drawPath(IosLabelGlyphs.buildPath(glyph, pen, d.TOP), fill)
            pen += glyph.advance
        }
    }

    // ----------------------------------------------------------------------------------- cell

    private fun drawCell(canvas: Canvas, v: IosVisual, alpha: Float, overrideTint: Int?) {
        val c = IosGeometry.Cell
        val tint = overrideTint ?: v.tint

        if (v.cellMode == IosCellMode.SINGLE) {
            // SINGLE draws the bars in the full artboard; the second row is hidden. The baseline is
            // the named SINGLE_BAR_BOTTOM (93.9), so bar 4's top is exactly TOP.
            drawCellBars(
                canvas, v.cellBars,
                RectF(c.LEFT, c.TOP, c.LEFT + c.BLOCK_W, c.SINGLE_BAR_BOTTOM),
                tint, alpha
            )
            return
        }

        when (v.cellRole) {
            // A per-slot DATA row uses the compressed bar row artboard, with no second row.
            IosCellRole.DATA -> drawCellBars(
                canvas, v.cellBars,
                RectF(c.LEFT, c.TOP, c.LEFT + c.DUAL_BLOCK_W, c.TOP + c.DUAL_ROW_H),
                tint, alpha
            )
            // A per-slot OTHER row uses the dot row artboard; Android 17 has no dots glyph, so the
            // other SIM renders as a second bars icon fitted into that row's box.
            IosCellRole.OTHER -> drawCellBars(
                canvas, v.cellDots,
                RectF(c.LEFT, c.TOP, c.LEFT + 3f * c.DUAL_PITCH + c.DOT_W, c.TOP + c.DOT_H),
                tint, alpha
            )
            // The stacked block keeps the full artboard: bars on top, the second SIM below.
            IosCellRole.BOTH -> {
                drawCellBars(
                    canvas, v.cellBars,
                    RectF(c.LEFT, c.TOP, c.LEFT + c.DUAL_BLOCK_W, c.TOP + c.DUAL_ROW_H),
                    tint, alpha
                )
                drawCellBars(
                    canvas, v.cellDots,
                    RectF(c.LEFT, c.DOT_TOP, c.LEFT + 3f * c.DUAL_PITCH + c.DOT_W, c.DOT_TOP + c.DOT_H),
                    tint, alpha
                )
            }
        }
    }

    /** One Android 17 bars icon, its level taken from [levelValue], fitted into [target]. */
    private fun drawCellBars(
        canvas: Canvas,
        levelValue: Float,
        target: RectF,
        tint: Int,
        alpha: Float
    ) {
        val level = levelValue.roundToInt().coerceIn(0, 4)
        val design = RectF(
            Android17Glyphs.CELL_INK_LEFT,
            Android17Glyphs.CELL_INK_TOP,
            Android17Glyphs.CELL_INK_RIGHT,
            Android17Glyphs.CELL_INK_BOTTOM
        )
        for (bar in Android17Glyphs.CELL[level]) {
            drawContours(
                canvas,
                arrayOf(bar.contour),
                design = design,
                target = target,
                colour = withAlpha(tint, bar.alpha, alpha)
            )
        }
    }

    /**
     * Fills [contours] into [target]: the [design] ink box is scaled with
     * `min(target.w/design.w, target.h/design.h)` and centred, so the drawn ink lands exactly on the
     * [IosGeometry.inkBox] the layout promises whenever the aspect ratios allow it.
     */
    private fun drawContours(
        canvas: Canvas,
        contours: Array<Android17Glyphs.Contour>,
        design: RectF,
        target: RectF,
        colour: Int
    ) {
        val scale = min(target.width() / design.width(), target.height() / design.height())
        if (scale <= 0f || !scale.isFinite()) return
        val paint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            style = Paint.Style.FILL
            color = colour
        }
        val saved = canvas.save()
        try {
            canvas.translate(
                target.centerX() - design.centerX() * scale,
                target.centerY() - design.centerY() * scale
            )
            canvas.scale(scale, scale)
            canvas.drawPath(Android17Glyphs.fillPath(contours), paint)
        } finally {
            canvas.restoreToCount(saved)
        }
    }

    /** `colour` with its own alpha multiplied by [factor] and then the drawable's [alpha]. */
    private fun withAlpha(colour: Int, factor: Float, alpha: Float): Int {
        val a = (Color.alpha(colour) * factor.coerceIn(0f, 1f) * alpha.coerceIn(0f, 1f))
            .roundToInt()
            .coerceIn(0, 255)
        return Color.argb(a, Color.red(colour), Color.green(colour), Color.blue(colour))
    }
}

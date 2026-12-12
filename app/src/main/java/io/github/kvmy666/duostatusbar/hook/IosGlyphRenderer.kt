package io.github.kvmy666.duostatusbar.hook

import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Matrix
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
 * the iOS seat and state model but draws the Android 17 batterymeter itself: the 12 x 20 canvas of
 * the framework config strings ThemedBatteryDrawable loads ([Android17Glyphs.BATTERY_PERIMETER] and
 * friends), fitted CONTAIN-centred into the battery seat. The frame is the tint at full ink, the
 * level fills the interior bottom-up (full at >= 95, like ThemedBatteryDrawable), charging knocks
 * the config bolt out of the body behind the 3-unit protection stroke, power-save draws the config
 * plus, and the percentage digits are fitted inside the interior.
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

    private fun drawBattery(canvas: Canvas, v: IosVisual, alpha: Float, overrideTint: Int?) {
        val fill = Paint(Paint.ANTI_ALIAS_FLAG).apply { style = Paint.Style.FILL }
        val g = Android17Glyphs

        // The dynamic fill is the tint for NORMAL; every fixed state colour is kept as-is.
        val bodyFill = if (v.batteryState == IosBatteryState.NORMAL) {
            overrideTint ?: v.batteryFillColor
        } else {
            v.batteryFillColor
        }
        val tint = overrideTint ?: v.tint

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

        // The 12 x 20 batterymeter canvas, CONTAIN-fitted and centred into the promised seat box.
        val seat = IosGeometry.inkBox(IosIconKind.BATTERY, v)
        val target = RectF(seat.left, seat.top, seat.right, seat.bottom)
        val design = RectF(
            g.BATTERY_INK_LEFT,
            g.BATTERY_INK_TOP,
            g.BATTERY_INK_RIGHT,
            g.BATTERY_INK_BOTTOM
        )
        val scale = min(target.width() / design.width(), target.height() / design.height())
        if (scale <= 0f || !scale.isFinite()) return
        val tx = target.centerX() - design.centerX() * scale
        val ty = target.centerY() - design.centerY() * scale
        val toArtboard = Matrix().apply {
            setScale(scale, scale)
            postTranslate(tx, ty)
        }

        // ThemedBatteryDrawable fills the interior mask bottom-up; at 95+ the fill is the whole
        // interior. The level rect already sits inside the mask, so no extra clip is needed.
        val level = v.batteryLevel.coerceIn(0f, 1f)
        val fillTop = if (level >= 0.95f) {
            g.BATTERY_FILL_TOP
        } else {
            g.BATTERY_FILL_TOP + (g.BATTERY_FILL_BOTTOM - g.BATTERY_FILL_TOP) * (1f - level)
        }

        val perimeter = g.fillPath(g.BATTERY_PERIMETER).apply { transform(toArtboard) }
        val levelPath = Path().apply {
            addRect(
                g.BATTERY_FILL_LEFT,
                fillTop,
                g.BATTERY_FILL_RIGHT,
                g.BATTERY_FILL_BOTTOM,
                Path.Direction.CW
            )
            transform(toArtboard)
        }
        val bolt = g.fillPath(g.BATTERY_BOLT).apply { transform(toArtboard) }
        val plus = g.fillPath(g.BATTERY_PLUS).apply { transform(toArtboard) }

        // The bolt's CLEAR protection stroke and the knockout digits both erase, so everything this
        // glyph paints shares one isolated layer whenever either can happen.
        val boltDrawn = !v.percentInside && v.boltOpacity > 0f
        val layer = if (knockout || boltDrawn) canvas.saveLayer(null, null) else -1
        try {
            // The body frame: outline wall and nub at full tint ink, exactly like the A17 single-tone
            // meter (dualTone=false draws perimeter and level in the same paint).
            fill.color = withAlpha(tint, 1f, alpha)
            canvas.drawPath(perimeter, fill)

            fill.color = withAlpha(bodyFill, 1f, alpha)
            canvas.drawPath(levelPath, fill)

            if (boltDrawn) {
                // ThemedBatteryDrawable cuts the bolt out of the unified body, then redraws the bolt
                // in the level colour behind a CLEAR protection stroke so the bolt never touches the
                // wall. The bolt is the same ink as the body, never white.
                val protection = Paint(Paint.ANTI_ALIAS_FLAG).apply {
                    style = Paint.Style.STROKE
                    strokeWidth = g.BATTERY_BOLT_STROKE * scale
                    strokeJoin = Paint.Join.ROUND
                    strokeCap = Paint.Cap.ROUND
                    xfermode = PorterDuffXfermode(PorterDuff.Mode.CLEAR)
                }
                canvas.drawPath(bolt, protection)
                fill.color = withAlpha(bodyFill, v.boltOpacity, alpha)
                canvas.drawPath(bolt, fill)
            } else if (v.batteryState == IosBatteryState.SAVER) {
                // Power save draws the config plus sign in the body colour over the level fill.
                fill.color = withAlpha(tint, 1f, alpha)
                canvas.drawPath(plus, fill)
            }

            if (v.percentInside) {
                // LOW/CHARGING/CHARGING_SAVER: solid white digits. NORMAL/SAVER/PLUGGED_NOT_CHARGING:
                // CLEAR stroke holes.
                drawPercentInside(
                    canvas,
                    v,
                    solid = solidDigits,
                    alpha = alpha,
                    interior = RectF(
                        tx + g.BATTERY_FILL_LEFT * scale,
                        ty + g.BATTERY_FILL_TOP * scale,
                        tx + g.BATTERY_FILL_RIGHT * scale,
                        ty + g.BATTERY_FILL_BOTTOM * scale
                    )
                )
            }
        } finally {
            if (layer != -1) canvas.restoreToCount(layer)
        }
    }

    /**
     * Draws the percentage digits as traced filled even-odd contours, scaled to fit the batterymeter
     * interior the way the A17 meter draws its percent: centred in [interior], sized by the drawn ink
     * box to 55 % of the interior height while keeping 90 % of the interior width clear.
     *
     * [solid] is the R11 solid-digit rule for LOW, CHARGING and CHARGING_SAVER: solid white digits.
     * Otherwise the digits are CLEAR fills so the body ink behind them shows through; glyph counters
     * stay body ink because they are holes of the even-odd path, not cleared areas. There is no inline
     * bolt: the A17 meter never draws the bolt and the percent together.
     */
    private fun drawPercentInside(
        canvas: Canvas,
        v: IosVisual,
        solid: Boolean,
        alpha: Float,
        interior: RectF
    ) {
        val pct = (v.batteryLevel * 100f).roundToInt().coerceIn(0, 100)
        val text = pct.toString()

        // ONE even-odd filled path for the whole percentage, laid out at natural cap size from a
        // zero pen; the ink box is measured from the path itself so the fit and the centring agree.
        val digits = Path().apply {
            fillType = Path.FillType.EVEN_ODD
            var pen = 0f
            for (ch in text) {
                val glyph = IosDigits.glyph(ch)
                addPath(IosDigits.buildPath(glyph, pen, 0f))
                pen += glyph.advance
            }
        }
        val natural = RectF()
        digits.computeBounds(natural, true)
        if (natural.isEmpty) return
        val capH = min(
            interior.height() * 0.55f,
            interior.width() * 0.9f * IosDigits.CAP_HEIGHT / natural.width()
        )
        val fit = capH / IosDigits.CAP_HEIGHT
        if (fit <= 0f || !fit.isFinite()) return
        val toInterior = Matrix().apply {
            setScale(fit, fit)
            postTranslate(
                interior.centerX() - natural.centerX() * fit,
                interior.centerY() - natural.centerY() * fit
            )
        }
        digits.transform(toInterior)

        val fill = Paint(Paint.ANTI_ALIAS_FLAG).apply { style = Paint.Style.FILL }
        if (solid) {
            fill.color = withAlpha(Color.WHITE, 1f, alpha)
            canvas.drawPath(digits, fill)
            return
        }
        fill.xfermode = PorterDuffXfermode(PorterDuff.Mode.CLEAR)
        canvas.drawPath(digits, fill)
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

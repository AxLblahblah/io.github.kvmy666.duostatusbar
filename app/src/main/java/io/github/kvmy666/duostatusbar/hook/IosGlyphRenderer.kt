package io.github.kvmy666.duostatusbar.hook

import android.graphics.Canvas
import android.graphics.Color
import android.graphics.Matrix
import android.graphics.Paint
import android.graphics.Path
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
 * ink-box placement (including the v3 block rows) keeps landing on the drawn ink. The battery is
 * the device's own A17 Compose battery ([Android17Glyphs.BATTERY_BODY], a 24 x 13.5 rounded rect
 * with a separate right cap on a 27 x 13.5 canvas, decoded from the uploaded A17 SystemUI APK),
 * fitted CONTAIN-centred into the battery seat. Its BatteryColors live here: the gutter is the body
 * silhouette filled with 45% ink on a dark bar / 20% on a light one (55% under the percent digits),
 * the level fill is a rounded rect left-anchored across the body and cut sharply at
 * `ceil(24 x level)` carrying the profile colour (solid ink, charging green, power-save yellow,
 * low red, plugged grey), the whole body takes the profile colour only when the battery is full,
 * the cap follows the body, and the device bolt and percent digit glyphs draw at 75% contrast ink.
 *
 * Dual SIM has two artboards besides the full block: when a per-slot row draws only the compressed
 * data bars or only the other SIM's indicator, the renderer uses the row artboard added to
 * [IosGeometry.Cell] so the row fills its stock slot. The full artboard remains the design source for
 * the stacked `BOTH` block; the other SIM's row renders as a second Android bars icon.
 */
internal object IosGlyphRenderer {

    /** The device's INTER_GLYPH_PADDING_PX between battery percent digits (UnifiedBattery.kt). */
    private const val BATTERY_INTER_GLYPH_PADDING = 0.8f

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
     * [alpha] multiplies every drawn colour's own alpha. [overrideTint] only sets the battery's theme
     * polarity (via [IosGeometry.isDarkInk]) and tints Wi-Fi and cellular; every battery colour comes
     * from the device's own BatteryColors: the ink gutter, the level-clipped profile fill (whole body
     * only when full), the fixed state fills ([IosVisual.batteryFillColor]) and 75% contrast percent
     * digits.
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

        // BatteryColors from the device's own Compose battery: the theme decides the polarity, not
        // the tint. Light ink (dark bar) = dark theme: the gutter is 45% white and the fill is solid
        // white; dark ink (light bar) = light theme: gutter 20% black, fill solid black.
        val lightInk = !IosGeometry.isDarkInk(overrideTint ?: v.tint)
        val gutterColor = if (lightInk) Color.WHITE else Color.BLACK

        val level = v.batteryLevel.coerceIn(0f, 1f)
        val stateFill = v.batteryState != IosBatteryState.NORMAL
        val isFull = level >= 1f

        // The 27 x 13.5 Compose battery canvas (body + gap + cap), CONTAIN-fitted and centred into
        // the promised seat box.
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

        val body = g.fillPath(g.BATTERY_BODY).apply { transform(toArtboard) }
        val cap = g.fillPath(g.BATTERY_CAP).apply { transform(toArtboard) }

        val bodyLeft = tx
        val bodyTop = ty
        val bodyRight = bodyLeft + g.BATTERY_BODY_RIGHT * scale
        val bodyBottom = ty + g.BATTERY_BODY_BOTTOM * scale
        // The device's scaledLevel: the clip edge is ceil(level / 100 * innerWidth).
        val fillEdge = bodyLeft + kotlin.math.ceil(g.BATTERY_BODY_RIGHT * level) * scale

        // The device's getBatteryFrameColor: only a full battery paints the whole body (and cap)
        // with the profile fill; otherwise the body keeps the BatteryColors background - 45% ink,
        // raised to 55% when the percent digits sit on it (backgroundWithGlyph) - and every state
        // colour (charging green, power-save yellow, low red, plugged grey) rides the level fill
        // instead, leaving the dark gutter behind it.
        val gutterAlpha = when {
            lightInk -> if (v.percentInside) 0.55f else 0.45f
            !stateFill && v.percentInside -> 0.55f
            else -> 0.20f
        }
        val frameColor = if (isFull) {
            withAlpha(v.batteryFillColor, 1f, alpha)
        } else {
            withAlpha(gutterColor, gutterAlpha, alpha)
        }
        fill.color = frameColor
        canvas.drawPath(body, fill)

        // The level fill: a rounded rect (r = 4) spanning the full body height, its unfilled right
        // part clipped away - exactly the Compose clipRect + drawRoundRect, so the left edge keeps
        // the body's rounded corners and the fill edge is a sharp vertical cut.
        if (!isFull && level > 0f) {
            val fillLayer = canvas.saveLayer(null, null)
            canvas.clipRect(bodyLeft, bodyTop, fillEdge, bodyBottom)
            canvas.clipPath(body)
            fill.color = withAlpha(v.batteryFillColor, 1f, alpha)
            canvas.drawRoundRect(
                bodyLeft, bodyTop, bodyRight, bodyBottom,
                g.BATTERY_BODY_RADIUS * scale, g.BATTERY_BODY_RADIUS * scale,
                fill
            )
            canvas.restoreToCount(fillLayer)
        }

        // The cap follows the same getBatteryFrameColor rule as the body.
        fill.color = frameColor
        canvas.drawPath(cap, fill)

        // Glyph ink: the non-default colour profiles draw their digits in 75% black in both
        // themes; the default profile keeps the theme's digits colour (75% black on a dark bar,
        // 90% white on a light one).
        val glyphColour = if (stateFill) {
            withAlpha(Color.BLACK, 0.75f, alpha)
        } else {
            withAlpha(if (lightInk) Color.BLACK else Color.WHITE, if (lightInk) 0.75f else 0.9f, alpha)
        }

        // The device bolt, drawn whenever the state shows one, in the attribution colour.
        if (v.boltOpacity > 0f) {
            fill.color = withAlpha(if (lightInk) Color.WHITE else Color.BLACK, v.boltOpacity, alpha)
            canvas.drawPath(g.fillPath(g.BATTERY_BOLT).apply { transform(toArtboard) }, fill)
        }

        if (v.percentInside) {
            drawDevicePercent(canvas, v, toArtboard, glyphColour, fill)
        }
    }

    /**
     * Draws the percentage digits the way the device's Compose battery lays them out: the device
     * [Android17Glyphs.BATTERY_DIGITS] paths at their per-glyph advances plus the device's 0.8-unit
     * inter-glyph padding, top-aligned on the 9.01-unit digit line, vertically centred in the body
     * and centred as a whole run in the body (BatteryBody's glyph loop). The device draws the number
     * at every level and never pushes it to the fill edge or drops it when the fill is narrow.
     */
    private fun drawDevicePercent(
        canvas: Canvas,
        v: IosVisual,
        toArtboard: Matrix,
        colour: Int,
        paint: Paint
    ) {
        val pct = kotlin.math.ceil(v.batteryLevel * 100f).toInt().coerceIn(0, 100)
        val text = pct.toString()
        var total = 0f
        for ((i, ch) in text.withIndex()) {
            val glyph = Android17Glyphs.BATTERY_DIGITS[ch] ?: return
            total += glyph.advance + (if (i == 0) 0f else BATTERY_INTER_GLYPH_PADDING)
        }
        val top = (Android17Glyphs.BATTERY_BODY_BOTTOM - Android17Glyphs.BATTERY_DIGIT_LINE_HEIGHT) / 2f
        val digits = Path().apply {
            fillType = Path.FillType.WINDING
            var pen = (Android17Glyphs.BATTERY_BODY_RIGHT - total) / 2f
            for (ch in text) {
                val glyph = Android17Glyphs.BATTERY_DIGITS[ch] ?: continue
                val glyphPath = Android17Glyphs.fillPath(glyph.contours)
                glyphPath.offset(pen, top)
                addPath(glyphPath)
                pen += glyph.advance + BATTERY_INTER_GLYPH_PADDING
            }
            transform(toArtboard)
        }

        paint.color = colour
        canvas.drawPath(digits, paint)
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

package io.github.kvmy666.duostatusbar.settings

/**
 * The user's liquid-glass appearance, phone-wide (app UI only — the SystemUI module never reads it).
 *
 * Every value is a percent of the Apple-derived token in `ui/GlassTokens`, so the defaults
 * (`100/100/true/100`) reproduce the shipped look exactly and a future token retune keeps the
 * user's intent:
 *  - [blur] scales every backdrop blur (navigation, cards, controls, scroll edges). 50..250.
 *  - [lens] scales the refraction lens; 0 switches the lens off (the cheapest quality step). 0..200.
 *  - [chromatic] turns the lens colour dispersion on or off.
 *  - [tint] scales the surface tint alpha. 0..200.
 */
data class GlassStyle(
    val blur: Int = DEFAULT.blur,
    val lens: Int = DEFAULT.lens,
    val chromatic: Boolean = DEFAULT.chromatic,
    val tint: Int = DEFAULT.tint
) {
    val blurScale: Float get() = blur / 100f
    val lensScale: Float get() = lens / 100f
    val tintScale: Float get() = tint / 100f
    val lensEnabled: Boolean get() = lens > 0

    /** Clamps every field back into its advertised range; a corrupt stored value stays usable. */
    fun clamped(): GlassStyle = copy(
        blur = blur.coerceIn(BLUR_MIN, BLUR_MAX),
        lens = lens.coerceIn(LENS_MIN, LENS_MAX),
        tint = tint.coerceIn(TINT_MIN, TINT_MAX)
    )

    companion object {
        val DEFAULT = GlassStyle(blur = 100, lens = 100, chromatic = true, tint = 100)

        const val BLUR_MIN = 50
        const val BLUR_MAX = 250
        const val LENS_MIN = 0
        const val LENS_MAX = 200
        const val TINT_MIN = 0
        const val TINT_MAX = 200
    }
}

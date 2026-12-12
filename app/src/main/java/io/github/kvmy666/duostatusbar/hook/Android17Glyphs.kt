package io.github.kvmy666.duostatusbar.hook

import android.graphics.Path

/**
 * GENERATED path tables for the Android 17 status-bar icons, extracted directly from the
 * android17-release SystemUI icon sources:
 *
 * - Wi-Fi: packages/SettingsLib/res/drawable/ic_wifi_0..3.xml, the vectors behind the
 *   newStatusBarIcons wifi set (WifiIcons.WIFI_FULL_ICONS), viewport 16.21 x 12. Each
 *   source <path> element (middle arc, outer arc, dot) becomes one [WifiShape] with the
 *   element's own fill alpha, filled separately exactly as VectorDrawable stacks them.
 * - Cellular: packages/SettingsLib/res/drawable/ic_mobile_0..4_4_bar.xml, the vectors
 *   SignalDrawable wraps (ic_mobile_level_list), viewport 16 x 12. Four rounded bars;
 *   the first `level` bars are full, the rest keep the source's 0.45 fill alpha ([Bar]).
 * - Battery: the Compose battery the device's own A17 SystemUI draws
 *   (statusbar/pipeline/battery UnifiedBatteryKt), decoded from the uploaded SystemUI APK: a
 *   24 x 13.5 rounded-rect body (r = 4) with a separate right cap on the 27 x 13.5 canvas
 *   ([BATTERY_BODY], [BATTERY_CAP]), plus the device bolt and percent digit glyphs
 *   ([BATTERY_BOLT], [BATTERY_DIGITS]); the BatteryColors live in the renderer.
 *
 * Contour winding is preserved. Do not edit the tables by hand; regenerate them from the
 * vectors instead.
 */
internal object Android17Glyphs {

    /** Segment op codes inside a contour table: [OP_LINE, x, y] or [OP_CUBIC, c1x, c1y, c2x, c2y, x, y]. */
    const val OP_LINE = 1f
    const val OP_CUBIC = 2f

    const val WIFI_INK_LEFT = 0.0053f
    const val WIFI_INK_TOP = 0f
    const val WIFI_INK_RIGHT = 16.2147f
    const val WIFI_INK_BOTTOM = 12f

    const val CELL_INK_LEFT = -0.001f
    const val CELL_INK_TOP = 0f
    const val CELL_INK_RIGHT = 15.999f
    const val CELL_INK_BOTTOM = 12f

    /** One closed contour: start point, then op-coded segments. */
    class Contour(val segments: FloatArray)

    /** One cell bar: its contour plus the source file's fill alpha. */
    class Bar(val contour: Contour, val alpha: Float)

    /**
     * One source VectorDrawable <path> element: its closed subpath and the element's fill
     * alpha (0.45 marks the dim arcs). Elements are filled separately, so their ink stacks
     * instead of interacting through the winding rule.
     */
    class WifiShape(val contours: Array<Contour>, val alpha: Float)

    /** Wi-Fi levels 0..3 (the A17 set has four drawn levels), one shape list per level. */
    val WIFI: Array<Array<WifiShape>> = arrayOf(
        arrayOf(
            WifiShape(
                arrayOf(
                Contour(floatArrayOf(
                    12.659f, 7.45f, 2f, 13.199f, 6.91f, 13.149f, 6.01f, 12.479f, 5.64f, 2f, 11.179f, 4.92f, 9.689f,
                    4.51f, 8.109f, 4.51f, 2f, 6.529f, 4.51f, 5.029f, 4.92f, 3.739f, 5.64f, 2f, 3.069f, 6.01f,
                    3.019f, 6.91f, 3.559f, 7.45f, 2f, 3.999f, 7.89f, 4.699f, 7.94f, 5.259f, 7.66f, 2f, 6.119f,
                    7.24f, 7.089f, 7f, 8.109f, 7f, 2f, 9.129f, 7f, 10.099f, 7.24f, 10.959f, 7.66f, 2f, 11.519f,
                    7.94f, 12.219f, 7.89f, 12.659f, 7.45f
                ))
                ),
                alpha = 0.45f
            ),
            WifiShape(
                arrayOf(
                Contour(floatArrayOf(
                    15.85f, 4.26f, 2f, 16.36f, 3.75f, 16.34f, 2.91f, 15.76f, 2.49f, 2f, 13.61f, 0.93f, 10.97f, 0f,
                    8.11f, 0f, 2f, 5.25f, 0f, 2.61f, 0.92f, 0.46f, 2.49f, 2f, -0.12f, 2.91f, -0.14f, 3.75f, 0.37f,
                    4.26f, 2f, 0.84f, 4.73f, 1.59f, 4.75f, 2.13f, 4.37f, 2f, 3.83f, 3.19f, 5.89f, 2.5f, 8.11f,
                    2.5f, 2f, 10.33f, 2.5f, 12.39f, 3.19f, 14.09f, 4.37f, 2f, 14.63f, 4.75f, 15.38f, 4.73f, 15.85f,
                    4.26f
                ))
                ),
                alpha = 0.45f
            ),
            WifiShape(
                arrayOf(
                Contour(floatArrayOf(
                    8.109f, 12f, 2f, 8.938f, 12f, 9.609f, 11.328f, 9.609f, 10.5f, 2f, 9.609f, 9.672f, 8.938f, 9f,
                    8.109f, 9f, 2f, 7.281f, 9f, 6.609f, 9.672f, 6.609f, 10.5f, 2f, 6.609f, 11.328f, 7.281f, 12f,
                    8.109f, 12f
                ))
                ),
                alpha = 0.45f
            )
        ),
        arrayOf(
            WifiShape(
                arrayOf(
                Contour(floatArrayOf(
                    12.659f, 7.45f, 2f, 13.199f, 6.91f, 13.149f, 6.01f, 12.479f, 5.64f, 2f, 11.179f, 4.92f, 9.689f,
                    4.51f, 8.109f, 4.51f, 2f, 6.529f, 4.51f, 5.029f, 4.92f, 3.739f, 5.64f, 2f, 3.069f, 6.01f,
                    3.019f, 6.91f, 3.559f, 7.45f, 2f, 3.999f, 7.89f, 4.699f, 7.94f, 5.259f, 7.66f, 2f, 6.119f,
                    7.24f, 7.089f, 7f, 8.109f, 7f, 2f, 9.129f, 7f, 10.099f, 7.24f, 10.959f, 7.66f, 2f, 11.519f,
                    7.94f, 12.219f, 7.89f, 12.659f, 7.45f
                ))
                ),
                alpha = 0.45f
            ),
            WifiShape(
                arrayOf(
                Contour(floatArrayOf(
                    15.85f, 4.26f, 2f, 16.36f, 3.75f, 16.34f, 2.91f, 15.76f, 2.49f, 2f, 13.61f, 0.93f, 10.97f, 0f,
                    8.11f, 0f, 2f, 5.25f, 0f, 2.61f, 0.92f, 0.46f, 2.49f, 2f, -0.12f, 2.91f, -0.14f, 3.75f, 0.37f,
                    4.26f, 2f, 0.84f, 4.73f, 1.59f, 4.75f, 2.13f, 4.37f, 2f, 3.83f, 3.19f, 5.89f, 2.5f, 8.11f,
                    2.5f, 2f, 10.33f, 2.5f, 12.39f, 3.19f, 14.09f, 4.37f, 2f, 14.63f, 4.75f, 15.38f, 4.73f, 15.85f,
                    4.26f
                ))
                ),
                alpha = 0.45f
            ),
            WifiShape(
                arrayOf(
                Contour(floatArrayOf(
                    8.109f, 12f, 2f, 8.938f, 12f, 9.609f, 11.328f, 9.609f, 10.5f, 2f, 9.609f, 9.672f, 8.938f, 9f,
                    8.109f, 9f, 2f, 7.281f, 9f, 6.609f, 9.672f, 6.609f, 10.5f, 2f, 6.609f, 11.328f, 7.281f, 12f,
                    8.109f, 12f
                ))
                ),
                alpha = 1f
            )
        ),
        arrayOf(
            WifiShape(
                arrayOf(
                Contour(floatArrayOf(
                    12.659f, 7.45f, 2f, 13.199f, 6.91f, 13.149f, 6.01f, 12.479f, 5.64f, 2f, 11.179f, 4.92f, 9.689f,
                    4.51f, 8.109f, 4.51f, 2f, 6.529f, 4.51f, 5.029f, 4.92f, 3.739f, 5.64f, 2f, 3.069f, 6.01f,
                    3.019f, 6.91f, 3.559f, 7.45f, 2f, 3.999f, 7.89f, 4.699f, 7.94f, 5.259f, 7.66f, 2f, 6.119f,
                    7.24f, 7.089f, 7f, 8.109f, 7f, 2f, 9.129f, 7f, 10.099f, 7.24f, 10.959f, 7.66f, 2f, 11.519f,
                    7.94f, 12.219f, 7.89f, 12.659f, 7.45f
                ))
                ),
                alpha = 1f
            ),
            WifiShape(
                arrayOf(
                Contour(floatArrayOf(
                    15.85f, 4.26f, 2f, 16.36f, 3.75f, 16.34f, 2.91f, 15.76f, 2.49f, 2f, 13.61f, 0.93f, 10.97f, 0f,
                    8.11f, 0f, 2f, 5.25f, 0f, 2.61f, 0.92f, 0.46f, 2.49f, 2f, -0.12f, 2.91f, -0.14f, 3.75f, 0.37f,
                    4.26f, 2f, 0.84f, 4.73f, 1.59f, 4.75f, 2.13f, 4.37f, 2f, 3.83f, 3.19f, 5.89f, 2.5f, 8.11f,
                    2.5f, 2f, 10.33f, 2.5f, 12.39f, 3.19f, 14.09f, 4.37f, 2f, 14.63f, 4.75f, 15.38f, 4.73f, 15.85f,
                    4.26f
                ))
                ),
                alpha = 0.45f
            ),
            WifiShape(
                arrayOf(
                Contour(floatArrayOf(
                    8.109f, 12f, 2f, 8.938f, 12f, 9.609f, 11.328f, 9.609f, 10.5f, 2f, 9.609f, 9.672f, 8.938f, 9f,
                    8.109f, 9f, 2f, 7.281f, 9f, 6.609f, 9.672f, 6.609f, 10.5f, 2f, 6.609f, 11.328f, 7.281f, 12f,
                    8.109f, 12f
                ))
                ),
                alpha = 1f
            )
        ),
        arrayOf(
            WifiShape(
                arrayOf(
                Contour(floatArrayOf(
                    12.659f, 7.45f, 2f, 13.199f, 6.91f, 13.149f, 6.01f, 12.479f, 5.64f, 2f, 11.179f, 4.92f, 9.689f,
                    4.51f, 8.109f, 4.51f, 2f, 6.529f, 4.51f, 5.029f, 4.92f, 3.739f, 5.64f, 2f, 3.069f, 6.01f,
                    3.019f, 6.91f, 3.559f, 7.45f, 2f, 3.999f, 7.89f, 4.699f, 7.94f, 5.259f, 7.66f, 2f, 6.119f,
                    7.24f, 7.089f, 7f, 8.109f, 7f, 2f, 9.129f, 7f, 10.099f, 7.24f, 10.959f, 7.66f, 2f, 11.519f,
                    7.94f, 12.219f, 7.89f, 12.659f, 7.45f
                ))
                ),
                alpha = 1f
            ),
            WifiShape(
                arrayOf(
                Contour(floatArrayOf(
                    15.85f, 4.26f, 2f, 16.36f, 3.75f, 16.34f, 2.91f, 15.76f, 2.49f, 2f, 13.61f, 0.93f, 10.97f, 0f,
                    8.11f, 0f, 2f, 5.25f, 0f, 2.61f, 0.92f, 0.46f, 2.49f, 2f, -0.12f, 2.91f, -0.14f, 3.75f, 0.37f,
                    4.26f, 2f, 0.84f, 4.73f, 1.59f, 4.75f, 2.13f, 4.37f, 2f, 3.83f, 3.19f, 5.89f, 2.5f, 8.11f,
                    2.5f, 2f, 10.33f, 2.5f, 12.39f, 3.19f, 14.09f, 4.37f, 2f, 14.63f, 4.75f, 15.38f, 4.73f, 15.85f,
                    4.26f
                ))
                ),
                alpha = 1f
            ),
            WifiShape(
                arrayOf(
                Contour(floatArrayOf(
                    8.109f, 12f, 2f, 8.938f, 12f, 9.609f, 11.328f, 9.609f, 10.5f, 2f, 9.609f, 9.672f, 8.938f, 9f,
                    8.109f, 9f, 2f, 7.281f, 9f, 6.609f, 9.672f, 6.609f, 10.5f, 2f, 6.609f, 11.328f, 7.281f, 12f,
                    8.109f, 12f
                ))
                ),
                alpha = 1f
            )
        )
    )

    /** Cell levels 0..4; unlit bars keep the source's 0.45 fill alpha. */
    val CELL: Array<Array<Bar>> = arrayOf(
        arrayOf(
            Bar(
                contour = Contour(floatArrayOf(
                    1.249f, 7f, 2f, 1.939f, 7f, 2.499f, 7.56f, 2.499f, 8.25f, 1f, 2.499f, 10.75f, 2f, 2.499f,
                    11.44f, 1.939f, 12f, 1.249f, 12f, 2f, 0.559f, 12f, -0.001f, 11.44f, -0.001f, 10.75f, 1f,
                    -0.001f, 8.25f, 2f, -0.001f, 7.56f, 0.559f, 7f, 1.249f, 7f
                )),
                alpha = 0.45f
            ),
            Bar(
                contour = Contour(floatArrayOf(
                    5.749f, 4.5f, 2f, 6.439f, 4.5f, 6.999f, 5.06f, 6.999f, 5.75f, 1f, 6.999f, 10.75f, 2f, 6.999f,
                    11.44f, 6.439f, 12f, 5.749f, 12f, 2f, 5.059f, 12f, 4.499f, 11.44f, 4.499f, 10.75f, 1f,
                    4.499f, 5.75f, 2f, 4.499f, 5.06f, 5.059f, 4.5f, 5.749f, 4.5f
                )),
                alpha = 0.45f
            ),
            Bar(
                contour = Contour(floatArrayOf(
                    10.249f, 2f, 2f, 10.939f, 2f, 11.499f, 2.56f, 11.499f, 3.25f, 1f, 11.499f, 10.75f, 2f,
                    11.499f, 11.44f, 10.939f, 12f, 10.249f, 12f, 2f, 9.559f, 12f, 8.999f, 11.44f, 8.999f, 10.75f,
                    1f, 8.999f, 3.25f, 2f, 8.999f, 2.56f, 9.559f, 2f, 10.249f, 2f
                )),
                alpha = 0.45f
            ),
            Bar(
                contour = Contour(floatArrayOf(
                    14.749f, 0f, 2f, 15.439f, 0f, 15.999f, 0.56f, 15.999f, 1.25f, 1f, 15.999f, 10.75f, 2f,
                    15.999f, 11.44f, 15.439f, 12f, 14.749f, 12f, 2f, 14.059f, 12f, 13.499f, 11.44f, 13.499f,
                    10.75f, 1f, 13.499f, 1.25f, 2f, 13.499f, 0.56f, 14.059f, 0f, 14.749f, 0f
                )),
                alpha = 0.45f
            )
        ),
        arrayOf(
            Bar(
                contour = Contour(floatArrayOf(
                    1.249f, 7f, 2f, 1.939f, 7f, 2.499f, 7.56f, 2.499f, 8.25f, 1f, 2.499f, 10.75f, 2f, 2.499f,
                    11.44f, 1.939f, 12f, 1.249f, 12f, 2f, 0.559f, 12f, -0.001f, 11.44f, -0.001f, 10.75f, 1f,
                    -0.001f, 8.25f, 2f, -0.001f, 7.56f, 0.559f, 7f, 1.249f, 7f
                )),
                alpha = 1f
            ),
            Bar(
                contour = Contour(floatArrayOf(
                    5.749f, 4.5f, 2f, 6.439f, 4.5f, 6.999f, 5.06f, 6.999f, 5.75f, 1f, 6.999f, 10.75f, 2f, 6.999f,
                    11.44f, 6.439f, 12f, 5.749f, 12f, 2f, 5.059f, 12f, 4.499f, 11.44f, 4.499f, 10.75f, 1f,
                    4.499f, 5.75f, 2f, 4.499f, 5.06f, 5.059f, 4.5f, 5.749f, 4.5f
                )),
                alpha = 0.45f
            ),
            Bar(
                contour = Contour(floatArrayOf(
                    10.249f, 2f, 2f, 10.939f, 2f, 11.499f, 2.56f, 11.499f, 3.25f, 1f, 11.499f, 10.75f, 2f,
                    11.499f, 11.44f, 10.939f, 12f, 10.249f, 12f, 2f, 9.559f, 12f, 8.999f, 11.44f, 8.999f, 10.75f,
                    1f, 8.999f, 3.25f, 2f, 8.999f, 2.56f, 9.559f, 2f, 10.249f, 2f
                )),
                alpha = 0.45f
            ),
            Bar(
                contour = Contour(floatArrayOf(
                    14.749f, 0f, 2f, 15.439f, 0f, 15.999f, 0.56f, 15.999f, 1.25f, 1f, 15.999f, 10.75f, 2f,
                    15.999f, 11.44f, 15.439f, 12f, 14.749f, 12f, 2f, 14.059f, 12f, 13.499f, 11.44f, 13.499f,
                    10.75f, 1f, 13.499f, 1.25f, 2f, 13.499f, 0.56f, 14.059f, 0f, 14.749f, 0f
                )),
                alpha = 0.45f
            )
        ),
        arrayOf(
            Bar(
                contour = Contour(floatArrayOf(
                    1.249f, 7f, 2f, 1.939f, 7f, 2.499f, 7.56f, 2.499f, 8.25f, 1f, 2.499f, 10.75f, 2f, 2.499f,
                    11.44f, 1.939f, 12f, 1.249f, 12f, 2f, 0.559f, 12f, -0.001f, 11.44f, -0.001f, 10.75f, 1f,
                    -0.001f, 8.25f, 2f, -0.001f, 7.56f, 0.559f, 7f, 1.249f, 7f
                )),
                alpha = 1f
            ),
            Bar(
                contour = Contour(floatArrayOf(
                    5.749f, 4.5f, 2f, 6.439f, 4.5f, 6.999f, 5.06f, 6.999f, 5.75f, 1f, 6.999f, 10.75f, 2f, 6.999f,
                    11.44f, 6.439f, 12f, 5.749f, 12f, 2f, 5.059f, 12f, 4.499f, 11.44f, 4.499f, 10.75f, 1f,
                    4.499f, 5.75f, 2f, 4.499f, 5.06f, 5.059f, 4.5f, 5.749f, 4.5f
                )),
                alpha = 1f
            ),
            Bar(
                contour = Contour(floatArrayOf(
                    10.249f, 2f, 2f, 10.939f, 2f, 11.499f, 2.56f, 11.499f, 3.25f, 1f, 11.499f, 10.75f, 2f,
                    11.499f, 11.44f, 10.939f, 12f, 10.249f, 12f, 2f, 9.559f, 12f, 8.999f, 11.44f, 8.999f, 10.75f,
                    1f, 8.999f, 3.25f, 2f, 8.999f, 2.56f, 9.559f, 2f, 10.249f, 2f
                )),
                alpha = 0.45f
            ),
            Bar(
                contour = Contour(floatArrayOf(
                    14.749f, 0f, 2f, 15.439f, 0f, 15.999f, 0.56f, 15.999f, 1.25f, 1f, 15.999f, 10.75f, 2f,
                    15.999f, 11.44f, 15.439f, 12f, 14.749f, 12f, 2f, 14.059f, 12f, 13.499f, 11.44f, 13.499f,
                    10.75f, 1f, 13.499f, 1.25f, 2f, 13.499f, 0.56f, 14.059f, 0f, 14.749f, 0f
                )),
                alpha = 0.45f
            )
        ),
        arrayOf(
            Bar(
                contour = Contour(floatArrayOf(
                    1.249f, 7f, 2f, 1.939f, 7f, 2.499f, 7.56f, 2.499f, 8.25f, 1f, 2.499f, 10.75f, 2f, 2.499f,
                    11.44f, 1.939f, 12f, 1.249f, 12f, 2f, 0.559f, 12f, -0.001f, 11.44f, -0.001f, 10.75f, 1f,
                    -0.001f, 8.25f, 2f, -0.001f, 7.56f, 0.559f, 7f, 1.249f, 7f
                )),
                alpha = 1f
            ),
            Bar(
                contour = Contour(floatArrayOf(
                    5.749f, 4.5f, 2f, 6.439f, 4.5f, 6.999f, 5.06f, 6.999f, 5.75f, 1f, 6.999f, 10.75f, 2f, 6.999f,
                    11.44f, 6.439f, 12f, 5.749f, 12f, 2f, 5.059f, 12f, 4.499f, 11.44f, 4.499f, 10.75f, 1f,
                    4.499f, 5.75f, 2f, 4.499f, 5.06f, 5.059f, 4.5f, 5.749f, 4.5f
                )),
                alpha = 1f
            ),
            Bar(
                contour = Contour(floatArrayOf(
                    10.249f, 2f, 2f, 10.939f, 2f, 11.499f, 2.56f, 11.499f, 3.25f, 1f, 11.499f, 10.75f, 2f,
                    11.499f, 11.44f, 10.939f, 12f, 10.249f, 12f, 2f, 9.559f, 12f, 8.999f, 11.44f, 8.999f, 10.75f,
                    1f, 8.999f, 3.25f, 2f, 8.999f, 2.56f, 9.559f, 2f, 10.249f, 2f
                )),
                alpha = 1f
            ),
            Bar(
                contour = Contour(floatArrayOf(
                    14.749f, 0f, 2f, 15.439f, 0f, 15.999f, 0.56f, 15.999f, 1.25f, 1f, 15.999f, 10.75f, 2f,
                    15.999f, 11.44f, 15.439f, 12f, 14.749f, 12f, 2f, 14.059f, 12f, 13.499f, 11.44f, 13.499f,
                    10.75f, 1f, 13.499f, 1.25f, 2f, 13.499f, 0.56f, 14.059f, 0f, 14.749f, 0f
                )),
                alpha = 0.45f
            )
        ),
        arrayOf(
            Bar(
                contour = Contour(floatArrayOf(
                    1.249f, 7f, 2f, 1.939f, 7f, 2.499f, 7.56f, 2.499f, 8.25f, 1f, 2.499f, 10.75f, 2f, 2.499f,
                    11.44f, 1.939f, 12f, 1.249f, 12f, 2f, 0.559f, 12f, -0.001f, 11.44f, -0.001f, 10.75f, 1f,
                    -0.001f, 8.25f, 2f, -0.001f, 7.56f, 0.559f, 7f, 1.249f, 7f
                )),
                alpha = 1f
            ),
            Bar(
                contour = Contour(floatArrayOf(
                    5.749f, 4.5f, 2f, 6.439f, 4.5f, 6.999f, 5.06f, 6.999f, 5.75f, 1f, 6.999f, 10.75f, 2f, 6.999f,
                    11.44f, 6.439f, 12f, 5.749f, 12f, 2f, 5.059f, 12f, 4.499f, 11.44f, 4.499f, 10.75f, 1f,
                    4.499f, 5.75f, 2f, 4.499f, 5.06f, 5.059f, 4.5f, 5.749f, 4.5f
                )),
                alpha = 1f
            ),
            Bar(
                contour = Contour(floatArrayOf(
                    10.249f, 2f, 2f, 10.939f, 2f, 11.499f, 2.56f, 11.499f, 3.25f, 1f, 11.499f, 10.75f, 2f,
                    11.499f, 11.44f, 10.939f, 12f, 10.249f, 12f, 2f, 9.559f, 12f, 8.999f, 11.44f, 8.999f, 10.75f,
                    1f, 8.999f, 3.25f, 2f, 8.999f, 2.56f, 9.559f, 2f, 10.249f, 2f
                )),
                alpha = 1f
            ),
            Bar(
                contour = Contour(floatArrayOf(
                    14.749f, 0f, 2f, 15.439f, 0f, 15.999f, 0.56f, 15.999f, 1.25f, 1f, 15.999f, 10.75f, 2f,
                    15.999f, 11.44f, 15.439f, 12f, 14.749f, 12f, 2f, 14.059f, 12f, 13.499f, 11.44f, 13.499f,
                    10.75f, 1f, 13.499f, 1.25f, 2f, 13.499f, 0.56f, 14.059f, 0f, 14.749f, 0f
                )),
                alpha = 1f
            )
        )
    )

    // -----------------------------------------------------------------------------------------
    // The battery meter is the Android 17 Compose status-bar battery, decoded glyph by glyph
    // from the uploaded A17 SystemUI APK (com.android.systemui.statusbar.pipeline.battery,
    // classes2.dex UnifiedBatteryKt / BatteryFrame / BatteryGlyph$*):
    // - BATTERY_BODY: RoundRect(0, 0, 24, 13.5, CornerRadius 4) - BatteryFrame.bodyPathSpec.
    //   The 21 x 12 nub SVG path string in the same <clinit> is dead code (never stored).
    // - BATTERY_CAP: the 1.5 x 6.027 pill BatteryFrame.capPathSpec, set 1.5 right of the body
    //   and vertically centred, so the whole ink box is 27 x 13.5.
    // - BATTERY_BOLT: the BatteryGlyph$Bolt path, 8 x 9 centred in the body.
    // - BATTERY_DIGITS: BatteryGlyph$Zero..Nine paths with their per-glyph advance/height.
    // The renderer supplies the BatteryColors: gutter White 45% (dark bar) / Black 20% (light
    // bar), solid ink fill, digits Black 75% (dark) / White 90% (light), White 75% over the
    // solid state fills.
    val BATTERY_BODY: Array<Contour> = arrayOf(
        Contour(floatArrayOf(
            4f, 0f, 1f, 20f, 0f, 2f, 22.209139f, 0f, 24f, 1.790861f, 24f, 4f, 1f, 24f, 9.5f, 2f, 24f, 11.709139f,
                22.209139f, 13.5f, 20f, 13.5f, 1f, 4f, 13.5f, 2f, 1.790861f, 13.5f, 0f, 11.709139f, 0f, 9.5f, 1f, 0f,
                4f, 2f, 0f, 1.790861f, 1.790861f, 0f, 4f, 0f
        )))
    )
    val BATTERY_CAP: Array<Contour> = arrayOf(
        Contour(floatArrayOf(
            25.8333f, 3.73645f, 1f, 25.5f, 3.73645f, 1f, 25.5f, 9.76355f, 1f, 25.8333f, 9.76355f, 2f, 26.4777f,
                9.76355f, 27f, 9.24125f, 27f, 8.59685f, 1f, 27f, 4.90315f, 2f, 27f, 4.25885f, 26.4777f, 3.73645f,
                25.8333f, 3.73645f
        )))
    )
    val BATTERY_BOLT: Array<Contour> = arrayOf(
        Contour(floatArrayOf(
            15.672f, 5.625f, 1f, 12.302f, 5.625f, 1f, 13.038f, 2.813f, 2f, 13.113f, 2.531f, 12.91f, 2.25f, 12.633f,
                2.25f, 2f, 12.515f, 2.25f, 12.398f, 2.306f, 12.324f, 2.396f, 1f, 8.09f, 7.301f, 2f, 7.898f, 7.526f,
                8.047f, 7.875f, 8.335f, 7.875f, 1f, 11.705f, 7.875f, 1f, 10.969f, 10.688f, 2f, 10.895f, 10.969f,
                11.097f, 11.25f, 11.374f, 11.25f, 2f, 11.492f, 11.25f, 11.609f, 11.194f, 11.684f, 11.104f, 1f, 15.917f,
                6.199f, 2f, 16.109f, 5.974f, 15.96f, 5.625f, 15.672f, 5.625f
        )))
    )
    /** One battery percent digit: closed contours plus its layout advance and ink height. */
    data class BatteryDigit(val contours: Array<Contour>, val advance: Float, val height: Float)

    const val BATTERY_DIGIT_LINE_HEIGHT = 9.01f

    val BATTERY_DIGITS: Map<Char, BatteryDigit> = mapOf(
        '0' to BatteryDigit(
            arrayOf(
                Contour(floatArrayOf(
                    3.578f, 9.01f, 2f, 2.502f, 9.01f, 1.636f, 8.598f, 0.98f, 7.774f, 2f, 0.328f, 6.95f, 0.002f, 5.858f,
                        0.002f, 4.498f, 2f, 0.002f, 3.138f, 0.328f, 2.048f, 0.98f, 1.228f, 2f, 1.636f, 0.408f, 2.502f,
                        -0.002f, 3.578f, -0.002f, 2f, 4.662f, -0.002f, 5.532f, 0.408f, 6.188f, 1.228f, 2f, 6.844f,
                        2.048f, 7.172f, 3.138f, 7.172f, 4.498f, 2f, 7.172f, 5.858f, 6.844f, 6.95f, 6.188f, 7.774f, 2f,
                        5.532f, 8.598f, 4.662f, 9.01f, 3.578f, 9.01f
                ))),
                Contour(floatArrayOf(
                    3.59f, 7.456f, 2f, 4.214f, 7.456f, 4.684f, 7.19f, 5f, 6.658f, 2f, 5.32f, 6.122f, 5.48f, 5.402f,
                        5.48f, 4.498f, 2f, 5.48f, 3.594f, 5.32f, 2.878f, 5f, 2.35f, 2f, 4.684f, 1.818f, 4.214f, 1.552f,
                        3.59f, 1.552f, 2f, 2.966f, 1.552f, 2.494f, 1.818f, 2.174f, 2.35f, 2f, 1.854f, 2.878f, 1.694f,
                        3.594f, 1.694f, 4.498f, 2f, 1.694f, 5.402f, 1.854f, 6.122f, 2.174f, 6.658f, 2f, 2.494f, 7.19f,
                        2.966f, 7.456f, 3.59f, 7.456f
                )))
            ),
            7.07f,
            9.01f
        ),
        '1' to BatteryDigit(
            arrayOf(
                Contour(floatArrayOf(
                    3.062f, 8.75f, 2f, 2.834f, 8.75f, 2.638f, 8.668f, 2.474f, 8.504f, 2f, 2.314f, 8.34f, 2.234f,
                        8.142f, 2.234f, 7.91f, 1f, 2.234f, 2.252f, 1f, 1.16f, 3.032f, 2f, 0.996f, 3.148f, 0.816f,
                        3.19f, 0.62f, 3.158f, 2f, 0.424f, 3.126f, 0.266f, 3.032f, 0.146f, 2.876f, 2f, 0.026f, 2.716f,
                        -0.018f, 2.534f, 0.014f, 2.33f, 2f, 0.046f, 2.126f, 0.146f, 1.966f, 0.314f, 1.85f, 1f, 2.642f,
                        0.17f, 2f, 2.698f, 0.126f, 2.76f, 0.086f, 2.828f, 0.05f, 2f, 2.9f, 0.014f, 2.992f, -0.004f,
                        3.104f, -0.004f, 2f, 3.328f, -0.004f, 3.516f, 0.076f, 3.668f, 0.236f, 2f, 3.82f, 0.392f,
                        3.896f, 0.584f, 3.896f, 0.812f, 1f, 3.896f, 7.91f, 2f, 3.896f, 8.142f, 3.814f, 8.34f, 3.65f,
                        8.504f, 2f, 3.486f, 8.668f, 3.29f, 8.75f, 3.062f, 8.75f
                )))
            ),
            3.89f,
            8.75f
        ),
        '2' to BatteryDigit(
            arrayOf(
                Contour(floatArrayOf(
                    0.922f, 8.8f, 2f, 0.662f, 8.8f, 0.442f, 8.714f, 0.262f, 8.542f, 2f, 0.086f, 8.366f, -0.002f,
                        8.152f, -0.002f, 7.9f, 2f, -0.002f, 7.756f, 0.028f, 7.628f, 0.088f, 7.516f, 2f, 0.148f, 7.404f,
                        0.218f, 7.31f, 0.298f, 7.234f, 1f, 2.77f, 4.762f, 2f, 3.166f, 4.378f, 3.482f, 4.022f, 3.718f,
                        3.694f, 2f, 3.958f, 3.366f, 4.078f, 3.038f, 4.078f, 2.71f, 2f, 4.078f, 2.358f, 3.97f, 2.076f,
                        3.754f, 1.864f, 2f, 3.542f, 1.648f, 3.248f, 1.54f, 2.872f, 1.54f, 2f, 2.628f, 1.54f, 2.426f,
                        1.578f, 2.266f, 1.654f, 2f, 2.106f, 1.73f, 1.96f, 1.84f, 1.828f, 1.984f, 2f, 1.696f, 2.124f,
                        1.58f, 2.276f, 1.48f, 2.44f, 2f, 1.384f, 2.604f, 1.244f, 2.714f, 1.06f, 2.77f, 2f, 0.88f,
                        2.822f, 0.696f, 2.804f, 0.508f, 2.716f, 2f, 0.324f, 2.624f, 0.2f, 2.478f, 0.136f, 2.278f, 2f,
                        0.072f, 2.078f, 0.094f, 1.854f, 0.202f, 1.606f, 2f, 0.31f, 1.358f, 0.494f, 1.104f, 0.754f,
                        0.844f, 2f, 1.018f, 0.58f, 1.328f, 0.374f, 1.684f, 0.226f, 2f, 2.04f, 0.074f, 2.462f, -0.002f,
                        2.95f, -0.002f, 2f, 3.79f, -0.002f, 4.47f, 0.242f, 4.99f, 0.73f, 2f, 5.514f, 1.218f, 5.776f,
                        1.842f, 5.776f, 2.602f, 2f, 5.776f, 3.094f, 5.664f, 3.544f, 5.44f, 3.952f, 2f, 5.216f, 4.36f,
                        4.848f, 4.806f, 4.336f, 5.29f, 1f, 2.308f, 7.258f, 1f, 2.326f, 7.3f, 1f, 5.314f, 7.3f, 2f,
                        5.522f, 7.3f, 5.7f, 7.374f, 5.848f, 7.522f, 2f, 5.996f, 7.67f, 6.07f, 7.846f, 6.07f, 8.05f, 2f,
                        6.07f, 8.254f, 5.996f, 8.43f, 5.848f, 8.578f, 2f, 5.7f, 8.726f, 5.522f, 8.8f, 5.314f, 8.8f, 1f,
                        0.922f, 8.8f
                )))
            ),
            6.07f,
            8.8f
        ),
        '3' to BatteryDigit(
            arrayOf(
                Contour(floatArrayOf(
                    2.968f, 9.01f, 2f, 2.408f, 9.01f, 1.934f, 8.93f, 1.546f, 8.77f, 2f, 1.158f, 8.606f, 0.83f, 8.378f,
                        0.562f, 8.086f, 2f, 0.298f, 7.794f, 0.128f, 7.526f, 0.052f, 7.282f, 2f, -0.024f, 7.038f,
                        -0.022f, 6.83f, 0.058f, 6.658f, 2f, 0.142f, 6.482f, 0.274f, 6.36f, 0.454f, 6.292f, 2f, 0.634f,
                        6.22f, 0.806f, 6.212f, 0.97f, 6.268f, 2f, 1.138f, 6.32f, 1.262f, 6.422f, 1.342f, 6.574f, 2f,
                        1.426f, 6.722f, 1.54f, 6.876f, 1.684f, 7.036f, 2f, 1.832f, 7.196f, 2.006f, 7.324f, 2.206f,
                        7.42f, 2f, 2.41f, 7.512f, 2.658f, 7.558f, 2.95f, 7.558f, 2f, 3.402f, 7.558f, 3.77f, 7.438f,
                        4.054f, 7.198f, 2f, 4.342f, 6.954f, 4.486f, 6.644f, 4.486f, 6.268f, 2f, 4.486f, 5.868f, 4.352f,
                        5.558f, 4.084f, 5.338f, 2f, 3.82f, 5.118f, 3.442f, 5.008f, 2.95f, 5.008f, 1f, 2.77f, 5.008f,
                        2f, 2.59f, 5.008f, 2.434f, 4.944f, 2.302f, 4.816f, 2f, 2.174f, 4.688f, 2.11f, 4.536f, 2.11f,
                        4.36f, 2f, 2.11f, 4.18f, 2.174f, 4.026f, 2.302f, 3.898f, 2f, 2.43f, 3.77f, 2.582f, 3.706f,
                        2.758f, 3.706f, 1f, 2.872f, 3.706f, 2f, 3.276f, 3.706f, 3.596f, 3.608f, 3.832f, 3.412f, 2f,
                        4.072f, 3.212f, 4.192f, 2.922f, 4.192f, 2.542f, 2f, 4.192f, 2.21f, 4.076f, 1.944f, 3.844f,
                        1.744f, 2f, 3.616f, 1.54f, 3.306f, 1.438f, 2.914f, 1.438f, 2f, 2.674f, 1.438f, 2.468f, 1.476f,
                        2.296f, 1.552f, 2f, 2.128f, 1.624f, 1.978f, 1.726f, 1.846f, 1.858f, 2f, 1.714f, 1.986f, 1.604f,
                        2.11f, 1.516f, 2.23f, 2f, 1.432f, 2.35f, 1.306f, 2.432f, 1.138f, 2.476f, 2f, 0.974f, 2.516f,
                        0.806f, 2.492f, 0.634f, 2.404f, 2f, 0.466f, 2.312f, 0.354f, 2.176f, 0.298f, 1.996f, 2f, 0.242f,
                        1.812f, 0.26f, 1.618f, 0.352f, 1.414f, 2f, 0.444f, 1.206f, 0.618f, 0.982f, 0.874f, 0.742f, 2f,
                        1.134f, 0.502f, 1.436f, 0.318f, 1.78f, 0.19f, 2f, 2.128f, 0.062f, 2.542f, -0.002f, 3.022f,
                        -0.002f, 2f, 3.918f, -0.002f, 4.61f, 0.218f, 5.098f, 0.658f, 2f, 5.586f, 1.098f, 5.83f, 1.652f,
                        5.83f, 2.32f, 2f, 5.83f, 2.804f, 5.708f, 3.204f, 5.464f, 3.52f, 2f, 5.22f, 3.836f, 4.872f,
                        4.064f, 4.42f, 4.204f, 1f, 4.42f, 4.252f, 2f, 4.972f, 4.376f, 5.402f, 4.618f, 5.71f, 4.978f,
                        2f, 6.018f, 5.338f, 6.172f, 5.806f, 6.172f, 6.382f, 2f, 6.172f, 7.126f, 5.89f, 7.75f, 5.326f,
                        8.254f, 2f, 4.766f, 8.758f, 3.98f, 9.01f, 2.968f, 9.01f
                )))
            ),
            6.18f,
            9.01f
        ),
        '4' to BatteryDigit(
            arrayOf(
                Contour(floatArrayOf(
                    4.882f, 8.79f, 2f, 4.662f, 8.79f, 4.47f, 8.71f, 4.306f, 8.55f, 2f, 4.146f, 8.386f, 4.066f, 8.19f,
                        4.066f, 7.962f, 1f, 4.066f, 6.198f, 1f, 4.18f, 5.916f, 1f, 4.18f, 1.422f, 1f, 4.834f, 2.04f,
                        1f, 4.144f, 2.04f, 1f, 1.624f, 5.526f, 1f, 4.726f, 5.526f, 1f, 5.116f, 5.46f, 1f, 6.19f, 5.46f,
                        2f, 6.386f, 5.46f, 6.554f, 5.53f, 6.694f, 5.67f, 2f, 6.834f, 5.81f, 6.904f, 5.978f, 6.904f,
                        6.174f, 2f, 6.904f, 6.37f, 6.834f, 6.538f, 6.694f, 6.678f, 2f, 6.554f, 6.818f, 6.386f, 6.888f,
                        6.19f, 6.888f, 1f, 1f, 6.888f, 2f, 0.716f, 6.888f, 0.478f, 6.796f, 0.286f, 6.612f, 2f, 0.094f,
                        6.428f, -0.002f, 6.202f, -0.002f, 5.934f, 2f, -0.002f, 5.802f, 0.018f, 5.692f, 0.058f, 5.604f,
                        2f, 0.098f, 5.516f, 0.146f, 5.432f, 0.202f, 5.352f, 1f, 3.724f, 0.48f, 2f, 3.82f, 0.348f,
                        3.946f, 0.236f, 4.102f, 0.144f, 2f, 4.262f, 0.048f, 4.436f, 0f, 4.624f, 0f, 2f, 4.928f, 0f,
                        5.184f, 0.11f, 5.392f, 0.33f, 2f, 5.6f, 0.546f, 5.704f, 0.81f, 5.704f, 1.122f, 1f, 5.704f,
                        7.962f, 2f, 5.704f, 8.19f, 5.622f, 8.386f, 5.458f, 8.55f, 2f, 5.298f, 8.71f, 5.106f, 8.79f,
                        4.882f, 8.79f
                )))
            ),
            6.91f,
            8.79f
        ),
        '5' to BatteryDigit(
            arrayOf(
                Contour(floatArrayOf(
                    2.94f, 8.794f, 2f, 2.392f, 8.794f, 1.92f, 8.71f, 1.524f, 8.542f, 2f, 1.132f, 8.374f, 0.8f, 8.14f,
                        0.528f, 7.84f, 2f, 0.26f, 7.54f, 0.096f, 7.27f, 0.036f, 7.03f, 2f, -0.024f, 6.79f, -0.008f,
                        6.586f, 0.084f, 6.418f, 2f, 0.176f, 6.25f, 0.306f, 6.134f, 0.474f, 6.07f, 2f, 0.642f, 6.006f,
                        0.808f, 5.998f, 0.972f, 6.046f, 2f, 1.14f, 6.094f, 1.266f, 6.188f, 1.35f, 6.328f, 2f, 1.434f,
                        6.468f, 1.542f, 6.618f, 1.674f, 6.778f, 2f, 1.81f, 6.934f, 1.976f, 7.06f, 2.172f, 7.156f, 2f,
                        2.368f, 7.252f, 2.606f, 7.3f, 2.886f, 7.3f, 2f, 3.346f, 7.3f, 3.716f, 7.164f, 3.996f, 6.892f,
                        2f, 4.276f, 6.62f, 4.416f, 6.256f, 4.416f, 5.8f, 2f, 4.416f, 5.36f, 4.278f, 5.006f, 4.002f,
                        4.738f, 2f, 3.726f, 4.47f, 3.38f, 4.336f, 2.964f, 4.336f, 2f, 2.728f, 4.336f, 2.522f, 4.38f,
                        2.346f, 4.468f, 2f, 2.17f, 4.552f, 2.03f, 4.632f, 1.926f, 4.708f, 2f, 1.77f, 4.808f, 1.608f,
                        4.876f, 1.44f, 4.912f, 2f, 1.276f, 4.948f, 1.094f, 4.926f, 0.894f, 4.846f, 2f, 0.682f, 4.762f,
                        0.516f, 4.614f, 0.396f, 4.402f, 2f, 0.28f, 4.19f, 0.236f, 3.968f, 0.264f, 3.736f, 1f, 0.624f,
                        0.904f, 2f, 0.652f, 0.656f, 0.766f, 0.444f, 0.966f, 0.268f, 2f, 1.166f, 0.088f, 1.392f,
                        -0.002f, 1.644f, -0.002f, 1f, 4.89f, -0.002f, 2f, 5.098f, -0.002f, 5.274f, 0.072f, 5.418f,
                        0.22f, 2f, 5.566f, 0.364f, 5.64f, 0.536f, 5.64f, 0.736f, 2f, 5.64f, 0.94f, 5.566f, 1.114f,
                        5.418f, 1.258f, 2f, 5.274f, 1.402f, 5.098f, 1.474f, 4.89f, 1.474f, 1f, 1.956f, 1.474f, 1f,
                        1.692f, 3.538f, 1f, 1.734f, 3.55f, 2f, 1.95f, 3.374f, 2.194f, 3.238f, 2.466f, 3.142f, 2f,
                        2.742f, 3.042f, 3.052f, 2.992f, 3.396f, 2.992f, 2f, 4.16f, 2.992f, 4.796f, 3.256f, 5.304f,
                        3.784f, 2f, 5.816f, 4.312f, 6.072f, 4.99f, 6.072f, 5.818f, 2f, 6.072f, 6.698f, 5.782f, 7.414f,
                        5.202f, 7.966f, 2f, 4.626f, 8.518f, 3.872f, 8.794f, 2.94f, 8.794f
                )))
            ),
            6.07f,
            8.8f
        ),
        '6' to BatteryDigit(
            arrayOf(
                Contour(floatArrayOf(
                    3.26f, 8.914f, 2f, 2.28f, 8.914f, 1.492f, 8.624f, 0.896f, 8.044f, 2f, 0.3f, 7.464f, 0.002f, 6.714f,
                        0.002f, 5.794f, 2f, 0.002f, 5.194f, 0.156f, 4.612f, 0.464f, 4.048f, 2f, 0.772f, 3.484f, 1.23f,
                        2.854f, 1.838f, 2.158f, 1f, 3.404f, 0.274f, 2f, 3.536f, 0.118f, 3.708f, 0.03f, 3.92f, 0.01f,
                        2f, 4.136f, -0.014f, 4.324f, 0.038f, 4.484f, 0.166f, 2f, 4.66f, 0.306f, 4.758f, 0.486f, 4.778f,
                        0.706f, 2f, 4.802f, 0.926f, 4.74f, 1.118f, 4.592f, 1.282f, 1f, 3.548f, 2.548f, 2f, 3.352f,
                        2.78f, 3.034f, 3.04f, 2.594f, 3.328f, 2f, 2.158f, 3.612f, 1.764f, 4.438f, 1.412f, 5.806f, 1f,
                        0.164f, 5.788f, 2f, 0.368f, 4.808f, 0.816f, 4.094f, 1.508f, 3.646f, 2f, 2.2f, 3.198f, 2.948f,
                        2.974f, 3.752f, 2.974f, 2f, 4.524f, 2.974f, 5.174f, 3.242f, 5.702f, 3.778f, 2f, 6.234f, 4.314f,
                        6.5f, 4.996f, 6.5f, 5.824f, 2f, 6.5f, 6.696f, 6.198f, 7.43f, 5.594f, 8.026f, 2f, 4.994f,
                        8.618f, 4.216f, 8.914f, 3.26f, 8.914f
                ))),
                Contour(floatArrayOf(
                    3.254f, 7.456f, 2f, 3.718f, 7.456f, 4.096f, 7.31f, 4.388f, 7.018f, 2f, 4.68f, 6.722f, 4.826f,
                        6.332f, 4.826f, 5.848f, 2f, 4.826f, 5.372f, 4.678f, 4.988f, 4.382f, 4.696f, 2f, 4.09f, 4.404f,
                        3.714f, 4.258f, 3.254f, 4.258f, 2f, 2.79f, 4.258f, 2.41f, 4.402f, 2.114f, 4.69f, 2f, 1.818f,
                        4.978f, 1.67f, 5.364f, 1.67f, 5.848f, 2f, 1.67f, 6.328f, 1.818f, 6.716f, 2.114f, 7.012f, 2f,
                        2.41f, 7.308f, 2.79f, 7.456f, 3.254f, 7.456f
                )))
            ),
            6.5f,
            8.91f
        ),
        '7' to BatteryDigit(
            arrayOf(
                Contour(floatArrayOf(
                    1.322f, 8.536f, 2f, 1.114f, 8.432f, 0.976f, 8.268f, 0.908f, 8.044f, 2f, 0.844f, 7.82f, 0.868f,
                        7.606f, 0.98f, 7.402f, 1f, 4.136f, 1.546f, 1f, 4.112f, 1.504f, 1f, 0.758f, 1.504f, 2f, 0.546f,
                        1.504f, 0.366f, 1.43f, 0.218f, 1.282f, 2f, 0.07f, 1.134f, -0.004f, 0.958f, -0.004f, 0.754f, 2f,
                        -0.004f, 0.546f, 0.07f, 0.368f, 0.218f, 0.22f, 2f, 0.366f, 0.072f, 0.546f, -0.002f, 0.758f,
                        -0.002f, 1f, 5.06f, -0.002f, 2f, 5.356f, -0.002f, 5.604f, 0.094f, 5.804f, 0.286f, 2f, 6.008f,
                        0.478f, 6.11f, 0.716f, 6.11f, 1f, 2f, 6.11f, 1.108f, 6.094f, 1.206f, 6.062f, 1.294f, 2f, 6.03f,
                        1.378f, 5.996f, 1.456f, 5.96f, 1.528f, 1f, 2.438f, 8.182f, 2f, 2.334f, 8.386f, 2.172f, 8.522f,
                        1.952f, 8.59f, 2f, 1.732f, 8.662f, 1.522f, 8.644f, 1.322f, 8.536f
                )))
            ),
            6.11f,
            8.64f
        ),
        '8' to BatteryDigit(
            arrayOf(
                Contour(floatArrayOf(
                    3.15f, 9.01f, 2f, 2.19f, 9.01f, 1.424f, 8.766f, 0.852f, 8.278f, 2f, 0.284f, 7.79f, 0f, 7.164f, 0f,
                        6.4f, 2f, 0f, 5.88f, 0.148f, 5.43f, 0.444f, 5.05f, 2f, 0.74f, 4.666f, 1.12f, 4.396f, 1.584f,
                        4.24f, 1f, 1.584f, 4.198f, 2f, 1.22f, 4.03f, 0.918f, 3.79f, 0.678f, 3.478f, 2f, 0.438f, 3.162f,
                        0.318f, 2.786f, 0.318f, 2.35f, 2f, 0.318f, 1.654f, 0.578f, 1.088f, 1.098f, 0.652f, 2f, 1.618f,
                        0.216f, 2.302f, -0.002f, 3.15f, -0.002f, 2f, 4.002f, -0.002f, 4.686f, 0.216f, 5.202f, 0.652f,
                        2f, 5.722f, 1.088f, 5.982f, 1.654f, 5.982f, 2.35f, 2f, 5.982f, 2.786f, 5.86f, 3.166f, 5.616f,
                        3.49f, 2f, 5.372f, 3.81f, 5.072f, 4.046f, 4.716f, 4.198f, 1f, 4.716f, 4.24f, 2f, 5.18f, 4.396f,
                        5.56f, 4.658f, 5.856f, 5.026f, 2f, 6.156f, 5.394f, 6.306f, 5.85f, 6.306f, 6.394f, 2f, 6.306f,
                        7.162f, 6.02f, 7.79f, 5.448f, 8.278f, 2f, 4.876f, 8.766f, 4.11f, 9.01f, 3.15f, 9.01f
                ))),
                Contour(floatArrayOf(
                    3.15f, 7.6f, 2f, 3.618f, 7.6f, 3.986f, 7.476f, 4.254f, 7.228f, 2f, 4.522f, 6.98f, 4.656f, 6.658f,
                        4.656f, 6.262f, 2f, 4.656f, 5.866f, 4.522f, 5.54f, 4.254f, 5.284f, 2f, 3.99f, 5.024f, 3.622f,
                        4.894f, 3.15f, 4.894f, 2f, 2.69f, 4.894f, 2.324f, 5.02f, 2.052f, 5.272f, 2f, 1.784f, 5.524f,
                        1.65f, 5.85f, 1.65f, 6.25f, 2f, 1.65f, 6.646f, 1.784f, 6.97f, 2.052f, 7.222f, 2f, 2.32f,
                        7.474f, 2.686f, 7.6f, 3.15f, 7.6f
                ))),
                Contour(floatArrayOf(
                    3.15f, 3.67f, 2f, 3.534f, 3.67f, 3.838f, 3.564f, 4.062f, 3.352f, 2f, 4.29f, 3.14f, 4.404f, 2.862f,
                        4.404f, 2.518f, 2f, 4.404f, 2.174f, 4.29f, 1.898f, 4.062f, 1.69f, 2f, 3.834f, 1.482f, 3.53f,
                        1.378f, 3.15f, 1.378f, 2f, 2.77f, 1.378f, 2.466f, 1.482f, 2.238f, 1.69f, 2f, 2.01f, 1.898f,
                        1.896f, 2.174f, 1.896f, 2.518f, 2f, 1.896f, 2.862f, 2.01f, 3.14f, 2.238f, 3.352f, 2f, 2.466f,
                        3.564f, 2.77f, 3.67f, 3.15f, 3.67f
                )))
            ),
            6.31f,
            9.01f
        ),
        '9' to BatteryDigit(
            arrayOf(
                Contour(floatArrayOf(
                    3.244f, 0.004f, 2f, 4.22f, 0.004f, 5.006f, 0.296f, 5.602f, 0.88f, 2f, 6.198f, 1.46f, 6.496f,
                        2.208f, 6.496f, 3.124f, 2f, 6.496f, 3.724f, 6.342f, 4.306f, 6.034f, 4.87f, 2f, 5.73f, 5.434f,
                        5.272f, 6.066f, 4.66f, 6.766f, 1f, 3.1f, 8.644f, 2f, 2.964f, 8.8f, 2.79f, 8.888f, 2.578f,
                        8.908f, 2f, 2.366f, 8.932f, 2.178f, 8.88f, 2.014f, 8.752f, 2f, 1.838f, 8.612f, 1.74f, 8.434f,
                        1.72f, 8.218f, 2f, 1.7f, 7.998f, 1.762f, 7.804f, 1.906f, 7.636f, 1f, 2.956f, 6.37f, 2f, 3.148f,
                        6.142f, 3.462f, 5.884f, 3.898f, 5.596f, 2f, 4.338f, 5.308f, 4.734f, 4.48f, 5.086f, 3.112f, 1f,
                        6.334f, 3.13f, 2f, 6.13f, 4.11f, 5.682f, 4.824f, 4.99f, 5.272f, 2f, 4.298f, 5.72f, 3.55f,
                        5.944f, 2.746f, 5.944f, 2f, 1.974f, 5.944f, 1.324f, 5.676f, 0.796f, 5.14f, 2f, 0.268f, 4.604f,
                        0.004f, 3.922f, 0.004f, 3.094f, 2f, 0.004f, 2.222f, 0.304f, 1.49f, 0.904f, 0.898f, 2f, 1.508f,
                        0.302f, 2.288f, 0.004f, 3.244f, 0.004f
                ))),
                Contour(floatArrayOf(
                    3.244f, 1.462f, 2f, 2.784f, 1.462f, 2.406f, 1.61f, 2.11f, 1.906f, 2f, 1.818f, 2.198f, 1.672f,
                        2.586f, 1.672f, 3.07f, 2f, 1.672f, 3.55f, 1.818f, 3.936f, 2.11f, 4.228f, 2f, 2.406f, 4.52f,
                        2.784f, 4.666f, 3.244f, 4.666f, 2f, 3.708f, 4.666f, 4.088f, 4.522f, 4.384f, 4.234f, 2f, 4.68f,
                        3.942f, 4.828f, 3.556f, 4.828f, 3.076f, 2f, 4.828f, 2.592f, 4.68f, 2.202f, 4.384f, 1.906f, 2f,
                        4.088f, 1.61f, 3.708f, 1.462f, 3.244f, 1.462f
                )))
            ),
            6.49f,
            8.91f
        )
    )

    // The Compose battery's ink bounds: body 0..24 plus gap 1.5 plus the 1.5-wide cap.
    const val BATTERY_INK_LEFT = 0f
    const val BATTERY_INK_TOP = 0f
    const val BATTERY_INK_RIGHT = 27f
    const val BATTERY_INK_BOTTOM = 13.5f
    const val BATTERY_BODY_RIGHT = 24f
    const val BATTERY_BODY_BOTTOM = 13.5f
    const val BATTERY_BODY_RADIUS = 4f
    const val BATTERY_CAP_GAP = 1.5f

    /** Builds the winding fill path for a contour list. */
    fun fillPath(contours: Array<Contour>): Path {
        val path = Path()
        path.fillType = Path.FillType.WINDING
        for (contour in contours) append(path, contour)
        return path
    }

    /** Appends one closed contour to [path]. */
    fun append(path: Path, contour: Contour) {
        val s = contour.segments
        path.moveTo(s[0], s[1])
        var i = 2
        while (i < s.size) {
            when (s[i].toInt()) {
                1 -> {
                    path.lineTo(s[i + 1], s[i + 2])
                    i += 3
                }
                2 -> {
                    path.cubicTo(s[i + 1], s[i + 2], s[i + 3], s[i + 4], s[i + 5], s[i + 6])
                    i += 7
                }
                else -> throw IllegalArgumentException("bad op at $i")
            }
        }
        path.close()
    }
}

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
 * - Battery: the unified status bar battery that BatteryMeterView draws when NewStatusBarIcons
 *   is enabled (packages/SystemUI battery unified/BatteryLayersDrawable): the frame path string
 *   R.string.battery_unified_frame_path_string and the cap path from battery_unified_frame.xml,
 *   both on the 24 x 14 canvas ([BATTERY_UNIFIED_FRAME], [BATTERY_UNIFIED_CAP]); the fill and its
 *   CLEAR stroke gap live in the renderer as BatteryFillDrawable constants.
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
    // The battery meter is the Android 17 unified status bar battery (packages/SystemUI battery
    // unified/BatteryLayersDrawable + BatteryFillDrawable, the drawable behind NewStatusBarIcons),
    // extracted verbatim from its sources, all on the 24 x 14 canvas:
    // - BATTERY_UNIFIED_FRAME: R.string.battery_unified_frame_path_string, the stroked body outline.
    // - BATTERY_UNIFIED_CAP: the cap path baked into battery_unified_frame.xml.
    // - battery_unified_frame_bg.xml fills the same frame path as the gutter behind the fill.
    // - BatteryFillDrawable fills right-anchored inside the frame and carves the gap to the stroke
    //   with a CLEAR stroke of the same path: width 1.5 + 2 x fillInset, fillInset 1.5 without
    //   foreground content (percent text) and 0 with it.
    val BATTERY_UNIFIED_FRAME: Array<Contour> = arrayOf(
        Contour(floatArrayOf(                    2.75f, 3f, 2f, 2.75f, 1.757f, 3.757f, 0.75f, 5f, 0.75f, 1f, 20f, 0.75f, 2f, 21.795f, 0.75f, 23.25f, 2.205f, 23.25f,
                    4f, 1f, 23.25f, 10f, 2f, 23.25f, 11.795f, 21.795f, 13.25f, 20f, 13.25f, 1f, 5f, 13.25f, 2f, 3.757f, 13.25f, 2.75f,
                    12.243f, 2.75f, 11f, 1f, 2.75f, 3f, 1f, 2.75f, 3f,))
    )
    val BATTERY_UNIFIED_CAP: Array<Contour> = arrayOf(
        Contour(floatArrayOf(                    0f, 4f, 2f, 0f, 3.448f, 0.448f, 3f, 1f, 3f, 1f, 1.5f, 3f, 1f, 1.5f, 11f, 1f, 1f, 11f, 2f, 0.448f, 11f, 0f, 10.552f,
                    0f, 10f, 1f, 0f, 4f, 1f, 0f, 4f,))
    )

    // The unified battery's ink bounds are the whole 24 x 14 drawable viewport: the 1.5-unit frame
    // stroke sits centred on the frame path, so its outer edge lands exactly on the viewport edges
    // (body path 2.75..23.25 / 0.75..13.25 +- 0.75 stroke), and the drawable clips there.
    const val BATTERY_INK_LEFT = 0f
    const val BATTERY_INK_TOP = 0f
    const val BATTERY_INK_RIGHT = 24f
    const val BATTERY_INK_BOTTOM = 14f

    // BatteryFillDrawable companion constants: the fill gutter and the frame stroke width.
    const val BATTERY_FILL_LEFT = 3.5f
    const val BATTERY_FILL_RIGHT = 22.5f
    const val BATTERY_FILL_INSET = 1.5f
    const val BATTERY_FRAME_STROKE = 1.5f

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

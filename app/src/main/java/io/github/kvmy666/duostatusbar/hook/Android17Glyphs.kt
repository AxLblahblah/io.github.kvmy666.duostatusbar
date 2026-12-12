package io.github.kvmy666.duostatusbar.hook

import android.graphics.Path

/**
 * GENERATED path tables for the Android 17 status-bar icons, taken from the framework-res
 * vectors in the SystemUI-Mod overlay (ic_wifi_signal_0..4.xml and
 * ic_signal_cellular_0_4_bar..4_4_bar.xml), with each file's group transform baked in.
 * Contour winding is preserved and every source <path> element becomes one [WifiShape], so
 * filling each shape with the nonzero rule reproduces the vectors exactly (the subpaths inside
 * one element interact through winding, as they do in the original VectorDrawable, while
 * separate elements never cancel each other).
 * Do not edit the tables by hand; regenerate them from the vectors instead.
 */
internal object Android17Glyphs {

    /** Segment op codes inside a contour table: [OP_LINE, x, y] or [OP_CUBIC, c1x, c1y, c2x, c2y, x, y]. */
    const val OP_LINE = 1f
    const val OP_CUBIC = 2f

    const val WIFI_INK_LEFT = 0f
    const val WIFI_INK_TOP = 2f
    const val WIFI_INK_RIGHT = 24f
    const val WIFI_INK_BOTTOM = 22f

    const val CELL_INK_LEFT = -0.0015f
    const val CELL_INK_TOP = 3f
    const val CELL_INK_RIGHT = 23.9985f
    const val CELL_INK_BOTTOM = 21f

    /** One closed contour: start point, then op-coded segments. */
    class Contour(val segments: FloatArray)

    /** One cell bar: its contour plus the source file's fill alpha. */
    class Bar(val contour: Contour, val alpha: Float)

    /**
     * One source VectorDrawable <path> element: its closed subpaths, which the nonzero rule
     * combines exactly as the original element was combined. Elements are drawn separately so
     * opposite-wound subpaths of different elements never cancel each other's ink.
     */
    class WifiShape(val contours: Array<Contour>)

    /** Wi-Fi levels 0..4, one shape list (source <path> elements) per level. */
    val WIFI: Array<Array<WifiShape>> = arrayOf(
        arrayOf(
            WifiShape(arrayOf(
                Contour(floatArrayOf(
                    12f, 4f, 2f, 15.42f, 4f, 18.73f,
                    5.27f, 21.3f, 7.53f, 1f, 12f, 18.85f,
                    1f, 2.7f, 7.53f, 2f, 5.27f, 5.27f,
                    8.58f, 4f, 12f, 4f
                )),
                Contour(floatArrayOf(
                    12f, 2f, 2f, 7.25f, 2f, 2.97f,
                    4.08f, 0f, 7.39f, 1f, 12f, 22f,
                    1f, 24f, 7.39f, 2f, 21.03f, 4.08f,
                    16.75f, 2f, 12f, 2f, 1f, 12f,
                    2f
                ))
            ))
        ),
        arrayOf(
            WifiShape(arrayOf(
                Contour(floatArrayOf(
                    12f, 2.01f, 2f, 7.25f, 2.01f, 2.97f,
                    4.09f, 0f, 7.4f, 1f, 12f, 22f,
                    1f, 24f, 7.4f, 2f, 21.03f, 4.09f,
                    16.75f, 2.01f, 12f, 2.01f
                )),
                Contour(floatArrayOf(
                    12f, 18.86f, 1f, 2.7f, 7.54f, 2f,
                    5.27f, 5.28f, 8.58f, 4.01f, 12f, 4.01f,
                    2f, 15.42f, 4.01f, 18.73f, 5.28f, 21.3f,
                    7.54f, 1f, 12f, 18.86f
                ))
            )),
            WifiShape(arrayOf(
                Contour(floatArrayOf(
                    16.42f, 16.63f, 1f, 12f, 22f, 1f,
                    7.58f, 16.63f, 2f, 7.73f, 15.89f, 8.06f,
                    15.2f, 8.53f, 14.64f, 2f, 9.35f, 13.64f,
                    10.6f, 13f, 12f, 13f, 2f, 13.4f,
                    13f, 14.65f, 13.64f, 15.47f, 14.64f, 2f,
                    15.94f, 15.2f, 16.27f, 15.89f, 16.42f, 16.63f
                ))
            ))
        ),
        arrayOf(
            WifiShape(arrayOf(
                Contour(floatArrayOf(
                    12f, 2f, 2f, 7.25f, 2f, 2.97f,
                    4.08f, 0f, 7.39f, 1f, 12f, 22f,
                    1f, 24f, 7.39f, 2f, 21.03f, 4.08f,
                    16.75f, 2f, 12f, 2f
                )),
                Contour(floatArrayOf(
                    12f, 18.85f, 1f, 2.7f, 7.53f, 2f,
                    5.27f, 5.27f, 8.58f, 4f, 12f, 4f,
                    2f, 15.42f, 4f, 18.73f, 5.27f, 21.3f,
                    7.53f, 1f, 12f, 18.85f
                ))
            )),
            WifiShape(arrayOf(
                Contour(floatArrayOf(
                    18.61f, 13.95f, 1f, 12f, 22f, 1f,
                    5.39f, 13.95f, 2f, 5.72f, 13.34f, 6.13f,
                    12.78f, 6.61f, 12.29f, 2f, 7.97f, 10.87f,
                    9.88f, 9.99f, 12f, 9.99f, 2f, 14.12f,
                    9.99f, 16.03f, 10.87f, 17.39f, 12.29f, 2f,
                    17.87f, 12.78f, 18.28f, 13.34f, 18.61f, 13.95f
                ))
            ))
        ),
        arrayOf(
            WifiShape(arrayOf(
                Contour(floatArrayOf(
                    12f, 2f, 2f, 7.25f, 2f, 2.97f,
                    4.08f, 0f, 7.39f, 1f, 12f, 22f,
                    1f, 24f, 7.39f, 2f, 21.03f, 4.08f,
                    16.75f, 2f, 12f, 2f
                )),
                Contour(floatArrayOf(
                    12f, 18.85f, 1f, 2.7f, 7.53f, 2f,
                    5.27f, 5.27f, 8.58f, 4f, 12f, 4f,
                    2f, 15.42f, 4f, 18.73f, 5.27f, 21.3f,
                    7.53f, 1f, 12f, 18.85f
                ))
            )),
            WifiShape(arrayOf(
                Contour(floatArrayOf(
                    20.7f, 11.41f, 1f, 12f, 22f, 1f,
                    3.3f, 11.41f, 2f, 3.68f, 10.89f, 4.1f,
                    10.42f, 4.56f, 9.98f, 2f, 6.49f, 8.13f,
                    9.1f, 6.99f, 12f, 6.99f, 2f, 14.9f,
                    6.99f, 17.51f, 8.12f, 19.44f, 9.98f, 2f,
                    19.9f, 10.41f, 20.33f, 10.89f, 20.7f, 11.41f
                ))
            ))
        ),
        arrayOf(
            WifiShape(arrayOf(
                Contour(floatArrayOf(
                    24f, 7.39f, 1f, 12f, 22f, 1f,
                    0f, 7.39f, 2f, 2.97f, 4.08f, 7.25f,
                    2f, 12f, 2f, 2f, 16.75f, 2f,
                    21.03f, 4.08f, 24f, 7.39f
                ))
            ))
        )
    )

    /** Cell levels 0..4; unlit bars keep the source's 0.45 fill alpha. */
    val CELL: Array<Array<Bar>> = arrayOf(
        arrayOf(
            Bar(
                contour = Contour(floatArrayOf(
                    1.8735f, 13.5f, 2f, 2.9085f, 13.5f, 3.7485f,
                    14.34f, 3.7485f, 15.375f, 1f, 3.7485f, 19.125f,
                    2f, 3.7485f, 20.16f, 2.9085f, 21f, 1.8735f,
                    21f, 2f, 0.8385f, 21f, -0.0015f, 20.16f,
                    -0.0015f, 19.125f, 1f, -0.0015f, 15.375f, 2f,
                    -0.0015f, 14.34f, 0.8385f, 13.5f, 1.8735f, 13.5f
                )),
                alpha = 0.45f
            ),
            Bar(
                contour = Contour(floatArrayOf(
                    8.6235f, 9.75f, 2f, 9.6585f, 9.75f, 10.4985f,
                    10.59f, 10.4985f, 11.625f, 1f, 10.4985f, 19.125f,
                    2f, 10.4985f, 20.16f, 9.6585f, 21f, 8.6235f,
                    21f, 2f, 7.5885f, 21f, 6.7485f, 20.16f,
                    6.7485f, 19.125f, 1f, 6.7485f, 11.625f, 2f,
                    6.7485f, 10.59f, 7.5885f, 9.75f, 8.6235f, 9.75f
                )),
                alpha = 0.45f
            ),
            Bar(
                contour = Contour(floatArrayOf(
                    15.3735f, 6f, 2f, 16.4085f, 6f, 17.2485f,
                    6.84f, 17.2485f, 7.875f, 1f, 17.2485f, 19.125f,
                    2f, 17.2485f, 20.16f, 16.4085f, 21f, 15.3735f,
                    21f, 2f, 14.3385f, 21f, 13.4985f, 20.16f,
                    13.4985f, 19.125f, 1f, 13.4985f, 7.875f, 2f,
                    13.4985f, 6.84f, 14.3385f, 6f, 15.3735f, 6f
                )),
                alpha = 0.45f
            ),
            Bar(
                contour = Contour(floatArrayOf(
                    22.1235f, 3f, 2f, 23.1585f, 3f, 23.9985f,
                    3.84f, 23.9985f, 4.875f, 1f, 23.9985f, 19.125f,
                    2f, 23.9985f, 20.16f, 23.1585f, 21f, 22.1235f,
                    21f, 2f, 21.0885f, 21f, 20.2485f, 20.16f,
                    20.2485f, 19.125f, 1f, 20.2485f, 4.875f, 2f,
                    20.2485f, 3.84f, 21.0885f, 3f, 22.1235f, 3f
                )),
                alpha = 0.45f
            )
        ),
        arrayOf(
            Bar(
                contour = Contour(floatArrayOf(
                    1.8735f, 13.5f, 2f, 2.9085f, 13.5f, 3.7485f,
                    14.34f, 3.7485f, 15.375f, 1f, 3.7485f, 19.125f,
                    2f, 3.7485f, 20.16f, 2.9085f, 21f, 1.8735f,
                    21f, 2f, 0.8385f, 21f, -0.0015f, 20.16f,
                    -0.0015f, 19.125f, 1f, -0.0015f, 15.375f, 2f,
                    -0.0015f, 14.34f, 0.8385f, 13.5f, 1.8735f, 13.5f
                )),
                alpha = 1f
            ),
            Bar(
                contour = Contour(floatArrayOf(
                    8.6235f, 9.75f, 2f, 9.6585f, 9.75f, 10.4985f,
                    10.59f, 10.4985f, 11.625f, 1f, 10.4985f, 19.125f,
                    2f, 10.4985f, 20.16f, 9.6585f, 21f, 8.6235f,
                    21f, 2f, 7.5885f, 21f, 6.7485f, 20.16f,
                    6.7485f, 19.125f, 1f, 6.7485f, 11.625f, 2f,
                    6.7485f, 10.59f, 7.5885f, 9.75f, 8.6235f, 9.75f
                )),
                alpha = 0.45f
            ),
            Bar(
                contour = Contour(floatArrayOf(
                    15.3735f, 6f, 2f, 16.4085f, 6f, 17.2485f,
                    6.84f, 17.2485f, 7.875f, 1f, 17.2485f, 19.125f,
                    2f, 17.2485f, 20.16f, 16.4085f, 21f, 15.3735f,
                    21f, 2f, 14.3385f, 21f, 13.4985f, 20.16f,
                    13.4985f, 19.125f, 1f, 13.4985f, 7.875f, 2f,
                    13.4985f, 6.84f, 14.3385f, 6f, 15.3735f, 6f
                )),
                alpha = 0.45f
            ),
            Bar(
                contour = Contour(floatArrayOf(
                    22.1235f, 3f, 2f, 23.1585f, 3f, 23.9985f,
                    3.84f, 23.9985f, 4.875f, 1f, 23.9985f, 19.125f,
                    2f, 23.9985f, 20.16f, 23.1585f, 21f, 22.1235f,
                    21f, 2f, 21.0885f, 21f, 20.2485f, 20.16f,
                    20.2485f, 19.125f, 1f, 20.2485f, 4.875f, 2f,
                    20.2485f, 3.84f, 21.0885f, 3f, 22.1235f, 3f
                )),
                alpha = 0.45f
            )
        ),
        arrayOf(
            Bar(
                contour = Contour(floatArrayOf(
                    1.8735f, 13.5f, 2f, 2.9085f, 13.5f, 3.7485f,
                    14.34f, 3.7485f, 15.375f, 1f, 3.7485f, 19.125f,
                    2f, 3.7485f, 20.16f, 2.9085f, 21f, 1.8735f,
                    21f, 2f, 0.8385f, 21f, -0.0015f, 20.16f,
                    -0.0015f, 19.125f, 1f, -0.0015f, 15.375f, 2f,
                    -0.0015f, 14.34f, 0.8385f, 13.5f, 1.8735f, 13.5f
                )),
                alpha = 1f
            ),
            Bar(
                contour = Contour(floatArrayOf(
                    8.6235f, 9.75f, 2f, 9.6585f, 9.75f, 10.4985f,
                    10.59f, 10.4985f, 11.625f, 1f, 10.4985f, 19.125f,
                    2f, 10.4985f, 20.16f, 9.6585f, 21f, 8.6235f,
                    21f, 2f, 7.5885f, 21f, 6.7485f, 20.16f,
                    6.7485f, 19.125f, 1f, 6.7485f, 11.625f, 2f,
                    6.7485f, 10.59f, 7.5885f, 9.75f, 8.6235f, 9.75f
                )),
                alpha = 1f
            ),
            Bar(
                contour = Contour(floatArrayOf(
                    15.3735f, 6f, 2f, 16.4085f, 6f, 17.2485f,
                    6.84f, 17.2485f, 7.875f, 1f, 17.2485f, 19.125f,
                    2f, 17.2485f, 20.16f, 16.4085f, 21f, 15.3735f,
                    21f, 2f, 14.3385f, 21f, 13.4985f, 20.16f,
                    13.4985f, 19.125f, 1f, 13.4985f, 7.875f, 2f,
                    13.4985f, 6.84f, 14.3385f, 6f, 15.3735f, 6f
                )),
                alpha = 0.45f
            ),
            Bar(
                contour = Contour(floatArrayOf(
                    22.1235f, 3f, 2f, 23.1585f, 3f, 23.9985f,
                    3.84f, 23.9985f, 4.875f, 1f, 23.9985f, 19.125f,
                    2f, 23.9985f, 20.16f, 23.1585f, 21f, 22.1235f,
                    21f, 2f, 21.0885f, 21f, 20.2485f, 20.16f,
                    20.2485f, 19.125f, 1f, 20.2485f, 4.875f, 2f,
                    20.2485f, 3.84f, 21.0885f, 3f, 22.1235f, 3f
                )),
                alpha = 0.45f
            )
        ),
        arrayOf(
            Bar(
                contour = Contour(floatArrayOf(
                    1.8735f, 13.5f, 2f, 2.9085f, 13.5f, 3.7485f,
                    14.34f, 3.7485f, 15.375f, 1f, 3.7485f, 19.125f,
                    2f, 3.7485f, 20.16f, 2.9085f, 21f, 1.8735f,
                    21f, 2f, 0.8385f, 21f, -0.0015f, 20.16f,
                    -0.0015f, 19.125f, 1f, -0.0015f, 15.375f, 2f,
                    -0.0015f, 14.34f, 0.8385f, 13.5f, 1.8735f, 13.5f
                )),
                alpha = 1f
            ),
            Bar(
                contour = Contour(floatArrayOf(
                    8.6235f, 9.75f, 2f, 9.6585f, 9.75f, 10.4985f,
                    10.59f, 10.4985f, 11.625f, 1f, 10.4985f, 19.125f,
                    2f, 10.4985f, 20.16f, 9.6585f, 21f, 8.6235f,
                    21f, 2f, 7.5885f, 21f, 6.7485f, 20.16f,
                    6.7485f, 19.125f, 1f, 6.7485f, 11.625f, 2f,
                    6.7485f, 10.59f, 7.5885f, 9.75f, 8.6235f, 9.75f
                )),
                alpha = 1f
            ),
            Bar(
                contour = Contour(floatArrayOf(
                    15.3735f, 6f, 2f, 16.4085f, 6f, 17.2485f,
                    6.84f, 17.2485f, 7.875f, 1f, 17.2485f, 19.125f,
                    2f, 17.2485f, 20.16f, 16.4085f, 21f, 15.3735f,
                    21f, 2f, 14.3385f, 21f, 13.4985f, 20.16f,
                    13.4985f, 19.125f, 1f, 13.4985f, 7.875f, 2f,
                    13.4985f, 6.84f, 14.3385f, 6f, 15.3735f, 6f
                )),
                alpha = 1f
            ),
            Bar(
                contour = Contour(floatArrayOf(
                    22.1235f, 3f, 2f, 23.1585f, 3f, 23.9985f,
                    3.84f, 23.9985f, 4.875f, 1f, 23.9985f, 19.125f,
                    2f, 23.9985f, 20.16f, 23.1585f, 21f, 22.1235f,
                    21f, 2f, 21.0885f, 21f, 20.2485f, 20.16f,
                    20.2485f, 19.125f, 1f, 20.2485f, 4.875f, 2f,
                    20.2485f, 3.84f, 21.0885f, 3f, 22.1235f, 3f
                )),
                alpha = 0.45f
            )
        ),
        arrayOf(
            Bar(
                contour = Contour(floatArrayOf(
                    1.8735f, 13.5f, 2f, 2.9085f, 13.5f, 3.7485f,
                    14.34f, 3.7485f, 15.375f, 1f, 3.7485f, 19.125f,
                    2f, 3.7485f, 20.16f, 2.9085f, 21f, 1.8735f,
                    21f, 2f, 0.8385f, 21f, -0.0015f, 20.16f,
                    -0.0015f, 19.125f, 1f, -0.0015f, 15.375f, 2f,
                    -0.0015f, 14.34f, 0.8385f, 13.5f, 1.8735f, 13.5f
                )),
                alpha = 1f
            ),
            Bar(
                contour = Contour(floatArrayOf(
                    8.6235f, 9.75f, 2f, 9.6585f, 9.75f, 10.4985f,
                    10.59f, 10.4985f, 11.625f, 1f, 10.4985f, 19.125f,
                    2f, 10.4985f, 20.16f, 9.6585f, 21f, 8.6235f,
                    21f, 2f, 7.5885f, 21f, 6.7485f, 20.16f,
                    6.7485f, 19.125f, 1f, 6.7485f, 11.625f, 2f,
                    6.7485f, 10.59f, 7.5885f, 9.75f, 8.6235f, 9.75f
                )),
                alpha = 1f
            ),
            Bar(
                contour = Contour(floatArrayOf(
                    15.3735f, 6f, 2f, 16.4085f, 6f, 17.2485f,
                    6.84f, 17.2485f, 7.875f, 1f, 17.2485f, 19.125f,
                    2f, 17.2485f, 20.16f, 16.4085f, 21f, 15.3735f,
                    21f, 2f, 14.3385f, 21f, 13.4985f, 20.16f,
                    13.4985f, 19.125f, 1f, 13.4985f, 7.875f, 2f,
                    13.4985f, 6.84f, 14.3385f, 6f, 15.3735f, 6f
                )),
                alpha = 1f
            ),
            Bar(
                contour = Contour(floatArrayOf(
                    22.1235f, 3f, 2f, 23.1585f, 3f, 23.9985f,
                    3.84f, 23.9985f, 4.875f, 1f, 23.9985f, 19.125f,
                    2f, 23.9985f, 20.16f, 23.1585f, 21f, 22.1235f,
                    21f, 2f, 21.0885f, 21f, 20.2485f, 20.16f,
                    20.2485f, 19.125f, 1f, 20.2485f, 4.875f, 2f,
                    20.2485f, 3.84f, 21.0885f, 3f, 22.1235f, 3f
                )),
                alpha = 1f
            )
        )
    )

    /** Builds the nonzero fill path for a contour list. */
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

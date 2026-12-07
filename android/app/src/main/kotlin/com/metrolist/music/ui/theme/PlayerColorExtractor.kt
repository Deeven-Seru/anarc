/**
 * Metrolist Project (C) 2026
 * Licensed under GPL-3.0 | See git history for contributors
 */

package com.metrolist.music.ui.theme

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.palette.graphics.Palette
import kotlin.math.abs

object PlayerColorExtractor {
    /**
     * Three colors for the animated now playing backdrop, taken from the cover
     * and kept distinct: the ranked swatches when they differ enough, hues turned
     * off the first when the cover is nearly one color.
     *
     * They are held dark enough for the white lyrics and controls drawn over them.
     */
    fun extractGradientColors(
        palette: Palette,
        fallbackColor: Int,
    ): List<Color> {
        val ranked = palette.rankedColors(3, fallbackColor).map { Color(it) }
        val base = ranked.firstOrNull() ?: Color(fallbackColor)
        val second =
            ranked.getOrNull(1)?.takeIf { it.distance(base) > 0.15f }
                ?: base.shiftHue(24f)
        val third =
            ranked.getOrNull(2)?.takeIf { it.distance(base) > 0.15f && it.distance(second) > 0.15f }
                ?: second.shiftHue(-40f)
        return listOf(base, second, third).map { it.forBackdrop() }
    }

    private fun Color.distance(other: Color): Float =
        abs(red - other.red) + abs(green - other.green) + abs(blue - other.blue)

    private fun Color.shiftHue(degrees: Float): Color {
        val hsv = FloatArray(3)
        android.graphics.Color.colorToHSV(toArgb(), hsv)
        hsv[0] = (hsv[0] + degrees + 360f) % 360f
        hsv[1] = (hsv[1] * 1.15f).coerceAtMost(1f)
        return Color(android.graphics.Color.HSVToColor(hsv))
    }

    private fun Color.forBackdrop(): Color {
        val hsv = FloatArray(3)
        android.graphics.Color.colorToHSV(toArgb(), hsv)
        hsv[2] = hsv[2].coerceIn(0.18f, 0.48f)
        return Color(android.graphics.Color.HSVToColor(hsv))
    }
}

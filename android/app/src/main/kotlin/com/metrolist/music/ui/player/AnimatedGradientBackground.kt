/**
 * Metrolist Project (C) 2026
 * Licensed under GPL-3.0 | See git history for contributors
 */

package com.metrolist.music.ui.player

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import kotlin.math.PI
import kotlin.math.cos
import kotlin.math.sin

/**
 * The now playing backdrop: the song's colors drifting over each other, in the
 * spirit of the desktop app's warped cover art.
 *
 * The motion runs only while [playing], and freezes in place when the music
 * pauses. The drawing is a few full-screen gradient fills whose offsets move with
 * one slowly advancing phase, so nothing recomposes per frame: only the canvas
 * redraws.
 */
@Composable
fun AnimatedGradientBackground(
    colors: List<Color>,
    playing: Boolean,
    modifier: Modifier = Modifier,
) {
    val base by animateColorAsState(colors.getOrElse(0) { Color.Black }, tween(900), label = "gradient0")
    val mid by animateColorAsState(colors.getOrElse(1) { Color.DarkGray }, tween(900), label = "gradient1")
    val top by animateColorAsState(colors.getOrElse(2) { Color.Black }, tween(900), label = "gradient2")

    var phase by remember { mutableFloatStateOf(0f) }
    LaunchedEffect(playing) {
        if (!playing) return@LaunchedEffect
        var last = withFrameNanos { it }
        var carry = 0f
        while (true) {
            withFrameNanos { now ->
                carry += ((now - last) / 1_000_000_000f).coerceAtMost(0.1f)
                last = now
                // 30 fps is plenty for a slow drift, and half the battery of 60.
                if (carry >= 1f / 30f) {
                    phase = (phase + carry * 0.05f) % (2f * PI.toFloat())
                    carry = 0f
                }
            }
        }
    }

    Canvas(modifier) {
        val w = size.width
        val h = size.height
        if (w <= 0f || h <= 0f) return@Canvas
        val t = phase

        // The ground gradient, slowly turning.
        val angle = t * 0.4f
        val reach = maxOf(w, h) * 0.7f
        drawRect(
            Brush.linearGradient(
                listOf(base, mid, top),
                start = Offset(w / 2f - cos(angle) * reach, h / 2f - sin(angle) * reach),
                end = Offset(w / 2f + cos(angle) * reach, h / 2f + sin(angle) * reach),
            ),
        )

        // Two pools of light drifting in opposite directions.
        drawRect(
            Brush.radialGradient(
                listOf(mid.copy(alpha = 0.75f), Color.Transparent),
                center = Offset(w * (0.5f + 0.32f * sin(t * 0.8f)), h * (0.32f + 0.18f * cos(t * 0.6f))),
                radius = w * 0.9f,
            ),
        )
        drawRect(
            Brush.radialGradient(
                listOf(top.copy(alpha = 0.6f), Color.Transparent),
                center = Offset(w * (0.5f - 0.28f * cos(t * 0.7f)), h * (0.7f + 0.14f * sin(t * 0.5f))),
                radius = w * 0.8f,
            ),
        )

        // Keep the lyrics and controls readable over any cover.
        drawRect(Color.Black.copy(alpha = 0.22f))
    }
}

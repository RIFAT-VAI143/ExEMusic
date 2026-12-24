/**
 * ExE Project (C) 2026
 * Licensed under GPL-3.0 | See git history for contributors
 */

package com.exe.music.ui.component

import android.provider.Settings
import android.view.HapticFeedbackConstants
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.withFrameNanos
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.graphics.ClipOp
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.clipPath
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.graphics.drawscope.scale
import androidx.compose.ui.graphics.drawscope.translate
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.VectorPath
import androidx.compose.ui.graphics.vector.toPath
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.res.vectorResource
import androidx.compose.ui.unit.dp
import com.exe.music.R
import kotlin.math.PI
import kotlin.math.hypot
import kotlin.math.pow
import kotlin.math.sin

/**
 * Cold-start intro, drawn over the already-composed app: a white disc springs in carrying the
 * black monogram, beats twice (with ripples and a haptic tick each), then zooms through the
 * camera -- the monogram outgrowing the disc for a layered tunnel -- and a hole opens from the
 * centre onto the live app underneath. One clock drives every layer, so it holds the display's
 * refresh rate with no per-phase animation state.
 *
 * The clock advances per frame, capped at [MAX_STEP_MS]: it runs while the app is still starting
 * up, and a wall-clock tween would skip the whole intro across one startup stall. A stall pauses
 * it instead. Skipped outright when the system animator scale is 0 (reduced motion).
 */
@Composable
fun ExEIntro(onFinished: () -> Unit) {
    LaunchedEffect(Unit) {
        onFinished()
    }
}

private const val TOTAL_MS = 1700f
private const val ZOOM_START = 1000f
private const val ZOOM_END = 1480f
private const val REVEAL_START = 1400f
private const val RIPPLE_MS = 600f
private const val PULSE_MS = 220f

/** Most the clock advances per frame (~two 60 Hz frames), so stalls pause rather than skip. */
private const val MAX_STEP_MS = 34f

/** Two eighth notes at 120 BPM: a "da-dum". */
private val BEATS_MS = listOf(600f, 850f)

private fun phase(t: Float, start: Float, end: Float) = ((t - start) / (end - start)).coerceIn(0f, 1f)

private fun pulse(dt: Float) = if (dt in 0f..PULSE_MS) sin(PI.toFloat() * dt / PULSE_MS) else 0f

private fun outCubic(x: Float) = 1f - (1f - x).pow(3)

private fun inCubic(x: Float) = x * x * x

private fun outBack(x: Float): Float {
    val c1 = 1.70158f
    val c3 = c1 + 1f
    return 1f + c3 * (x - 1f).pow(3) + c1 * (x - 1f).pow(2)
}

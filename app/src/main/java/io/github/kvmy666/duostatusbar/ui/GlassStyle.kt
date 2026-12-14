package io.github.kvmy666.duostatusbar.ui

import android.content.Context
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Stable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.platform.LocalContext
import io.github.kvmy666.duostatusbar.settings.DuoPrefs
import io.github.kvmy666.duostatusbar.settings.GlassStyle

/**
 * The glass style every live surface reads. Provided at the shell, so one edit restyles the
 * navigation bar, the cards, the scroll edges and every control at once.
 */
val LocalGlassStyle = staticCompositionLocalOf { GlassStyle.DEFAULT }

/**
 * Owns the phone-wide [GlassStyle]: a Compose state for live redraws plus a write-through to
 * [DuoPrefs] so the look survives process death. Not `rememberSaveable` — the prefs are the
 * persisted store and a saved-instance state copy would fight them on process restore.
 */
@Stable
class GlassStyleState(initial: GlassStyle) {
    var style by mutableStateOf(initial)
        private set

    fun update(context: Context, transform: (GlassStyle) -> GlassStyle) {
        val next = transform(style).clamped()
        DuoPrefs.writeGlassStyle(context, next)
        style = next
    }

    fun reset(context: Context) {
        DuoPrefs.writeGlassStyle(context, GlassStyle.DEFAULT)
        style = GlassStyle.DEFAULT
    }
}

/** Loads the stored style once per shell; the state instance identity is stable for the process. */
@Composable
fun rememberGlassStyleState(): GlassStyleState {
    val context = LocalContext.current
    return remember { GlassStyleState(DuoPrefs.glassStyle(context)) }
}

/** The style in force for the current composition (shell-provided; defaults keep previews honest). */
@Composable
fun currentGlassStyle(): GlassStyle = LocalGlassStyle.current

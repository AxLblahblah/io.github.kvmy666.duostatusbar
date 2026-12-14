package io.github.kvmy666.duostatusbar.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import io.github.kvmy666.duostatusbar.R
import io.github.kvmy666.duostatusbar.settings.GlassStyle

/**
 * The Liquid glass card: the user's controls for the app's own liquid-glass material.
 *
 * The style is phone-wide app chrome (never part of the per-orientation status-bar wire), so the
 * card is always enabled and writes through [GlassStyleState]. The live preview is the page itself:
 * every control on it is drawn with the same material, so dragging a slider restyles the card
 * you are touching, the navigation bar and every switch at once.
 */
@Composable
internal fun GlassSection(matches: SearchGate) {
    val state = rememberGlassStyleState()
    val context = androidx.compose.ui.platform.LocalContext.current
    val style = state.style
    if (matches(
            stringResource(R.string.section_glass),
            stringResource(R.string.settings_glass_blur),
            stringResource(R.string.settings_glass_lens),
            stringResource(R.string.settings_glass_chromatic),
            stringResource(R.string.settings_glass_tint)
        )
    ) GlassCard(
        shape = RoundedCornerShape(22.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f)
        ),
        modifier = Modifier.fillMaxWidth()
    ) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            SectionTitle(stringResource(R.string.section_glass))
            Text(
                text = stringResource(R.string.settings_glass_detail),
                style = MaterialTheme.typography.bodySmall
            )
            LabelledSlider(
                label = "${stringResource(R.string.settings_glass_blur)} ${style.blur}%",
                value = style.blur.toFloat(),
                range = GlassStyle.BLUR_MIN.toFloat()..GlassStyle.BLUR_MAX.toFloat(),
                onChange = { state.update(context) { s -> s.copy(blur = it.toInt()) } }
            )
            LabelledSlider(
                label = "${stringResource(R.string.settings_glass_lens)} ${style.lens}%",
                value = style.lens.toFloat(),
                range = GlassStyle.LENS_MIN.toFloat()..GlassStyle.LENS_MAX.toFloat(),
                onChange = { state.update(context) { s -> s.copy(lens = it.toInt()) } }
            )
            Text(
                text = stringResource(R.string.settings_glass_lens_detail),
                style = MaterialTheme.typography.bodySmall
            )
            SettingSwitch(
                label = stringResource(R.string.settings_glass_chromatic),
                detail = stringResource(R.string.settings_glass_chromatic_detail),
                checked = style.chromatic,
                enabled = style.lensEnabled
            ) { state.update(context) { s -> s.copy(chromatic = it) } }
            LabelledSlider(
                label = "${stringResource(R.string.settings_glass_tint)} ${style.tint}%",
                value = style.tint.toFloat(),
                range = GlassStyle.TINT_MIN.toFloat()..GlassStyle.TINT_MAX.toFloat(),
                onChange = { state.update(context) { s -> s.copy(tint = it.toInt()) } }
            )
            TextButton(
                onClick = { state.reset(context) },
                enabled = style != GlassStyle.DEFAULT
            ) {
                Text(stringResource(R.string.settings_glass_reset))
            }
        }
    }
}

/**
 * ExEMusic Project (C) 2026
 * Licensed under GPL-3.0 | See git history for contributors
 */

package com.exemusic.music.ui.component

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.exemusic.music.R

/**
 * The ExEMusic brand mark uses the supplied metallic-blue logo artwork. It is not tinted by theme.
 * It preserves the original logo colours across themes.
 */
@Composable
fun ExEMusicLogo(modifier: Modifier = Modifier, size: Dp = 20.dp) {
    Image(
        painter = painterResource(R.drawable.exemusic_logo),
        contentDescription = null,
        modifier = modifier.size(size),
    )
}

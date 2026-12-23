/**
 * ExE Project (C) 2026
 * Licensed under GPL-3.0 | See git history for contributors
 */

package com.exe.music.ui.component

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.size
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import com.exe.music.R

/**
 * The ExE metallic wordmark, retaining its original blue edge lighting. Neutral on
 * purpose: it never takes the artwork-derived accent, so the brand mark reads the
 * same on every screen.
 */
@Composable
fun ExELogo(modifier: Modifier = Modifier, size: Dp = 20.dp) {
    Image(
        painter = painterResource(R.drawable.exe_logo),
        contentDescription = null,
        modifier = modifier.size(size),
    )
}

/**
 * ExEMusic Project (C) 2026
 * Licensed under GPL-3.0 | See git history for contributors
 */

package com.exe.music.extensions

fun <T> tryOrNull(block: () -> T): T? =
    try {
        block()
    } catch (e: Exception) {
        null
    }

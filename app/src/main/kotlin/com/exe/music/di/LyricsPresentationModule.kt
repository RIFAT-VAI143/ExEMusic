package com.exe.music.di

import com.exe.music.viewmodels.LyricsAppearanceViewModel
import com.exe.music.viewmodels.LyricsMenuViewModel
import com.exe.music.viewmodels.LyricsProviderViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val lyricsPresentationModule = module {
    viewModelOf(::LyricsAppearanceViewModel)
    viewModelOf(::LyricsMenuViewModel)
    viewModelOf(::LyricsProviderViewModel)
}

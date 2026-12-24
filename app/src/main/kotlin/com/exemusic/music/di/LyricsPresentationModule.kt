package com.exemusic.music.di

import com.exemusic.music.viewmodels.LyricsAppearanceViewModel
import com.exemusic.music.viewmodels.LyricsMenuViewModel
import com.exemusic.music.viewmodels.LyricsProviderViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val lyricsPresentationModule = module {
    viewModelOf(::LyricsAppearanceViewModel)
    viewModelOf(::LyricsMenuViewModel)
    viewModelOf(::LyricsProviderViewModel)
}

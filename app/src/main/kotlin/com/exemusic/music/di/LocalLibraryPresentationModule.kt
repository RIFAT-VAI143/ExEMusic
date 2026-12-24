package com.exemusic.music.di

import com.exemusic.music.ui.screens.library.LocalMusicViewModel
import com.exemusic.music.ui.screens.library.apple.AppleLibraryViewModel
import com.exemusic.music.ui.screens.library.apple.AppleLocalSongsViewModel
import com.exemusic.music.viewmodels.LocalHomeViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val localLibraryPresentationModule = module {
    viewModelOf(::LocalMusicViewModel)
    viewModelOf(::LocalHomeViewModel)
    viewModelOf(::AppleLibraryViewModel)
    viewModelOf(::AppleLocalSongsViewModel)
}

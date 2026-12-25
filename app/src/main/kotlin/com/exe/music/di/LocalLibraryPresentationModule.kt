package com.exe.music.di

import com.exe.music.ui.screens.library.LocalMusicViewModel
import com.exe.music.ui.screens.library.apple.AppleLibraryViewModel
import com.exe.music.ui.screens.library.apple.AppleLocalSongsViewModel
import com.exe.music.viewmodels.LocalHomeViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val localLibraryPresentationModule = module {
    viewModelOf(::LocalMusicViewModel)
    viewModelOf(::LocalHomeViewModel)
    viewModelOf(::AppleLibraryViewModel)
    viewModelOf(::AppleLocalSongsViewModel)
}

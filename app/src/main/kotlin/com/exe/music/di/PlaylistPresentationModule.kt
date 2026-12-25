package com.exe.music.di

import com.exe.music.viewmodels.AppleMusicImportViewModel
import com.exe.music.viewmodels.AutoPlaylistViewModel
import com.exe.music.viewmodels.PlaylistsViewModel
import com.exe.music.viewmodels.SpotifyImportViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val playlistPresentationModule = module {
    viewModelOf(::PlaylistsViewModel)
    viewModelOf(::AutoPlaylistViewModel)
    viewModelOf(::SpotifyImportViewModel)
    viewModelOf(::AppleMusicImportViewModel)
}

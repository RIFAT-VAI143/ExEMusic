package com.exemusic.music.di

import com.exemusic.music.viewmodels.AppleMusicImportViewModel
import com.exemusic.music.viewmodels.AutoPlaylistViewModel
import com.exemusic.music.viewmodels.PlaylistsViewModel
import com.exemusic.music.viewmodels.SpotifyImportViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val playlistPresentationModule = module {
    viewModelOf(::PlaylistsViewModel)
    viewModelOf(::AutoPlaylistViewModel)
    viewModelOf(::SpotifyImportViewModel)
    viewModelOf(::AppleMusicImportViewModel)
}

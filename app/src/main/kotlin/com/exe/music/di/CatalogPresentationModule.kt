package com.exe.music.di

import com.exe.music.viewmodels.AlbumViewModel
import com.exe.music.viewmodels.AiDjSetViewModel
import com.exe.music.viewmodels.ArtistAlbumsViewModel
import com.exe.music.viewmodels.ArtistViewModel
import com.exe.music.viewmodels.ArtistSongsViewModel
import com.exe.music.viewmodels.SongInsightViewModel
import com.exe.music.viewmodels.TopPlaylistViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val catalogPresentationModule = module {
    viewModelOf(::AlbumViewModel)
    viewModelOf(::ArtistViewModel)
    viewModelOf(::ArtistSongsViewModel)
    viewModelOf(::ArtistAlbumsViewModel)
    viewModelOf(::TopPlaylistViewModel)
    viewModelOf(::AiDjSetViewModel)
    viewModelOf(::SongInsightViewModel)
}

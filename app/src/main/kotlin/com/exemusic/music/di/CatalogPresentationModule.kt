package com.exemusic.music.di

import com.exemusic.music.viewmodels.AlbumViewModel
import com.exemusic.music.viewmodels.AiDjSetViewModel
import com.exemusic.music.viewmodels.ArtistAlbumsViewModel
import com.exemusic.music.viewmodels.ArtistViewModel
import com.exemusic.music.viewmodels.ArtistSongsViewModel
import com.exemusic.music.viewmodels.SongInsightViewModel
import com.exemusic.music.viewmodels.TopPlaylistViewModel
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

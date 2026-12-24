package com.exemusic.music.di

import com.exemusic.music.viewmodels.LibraryAlbumsViewModel
import com.exemusic.music.viewmodels.LibraryArtistsViewModel
import com.exemusic.music.viewmodels.LibraryMixViewModel
import com.exemusic.music.viewmodels.LibraryPlaylistsViewModel
import com.exemusic.music.viewmodels.LibrarySongsViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val librarySectionsPresentationModule = module {
    viewModelOf(::LibrarySongsViewModel)
    viewModelOf(::LibraryArtistsViewModel)
    viewModelOf(::LibraryAlbumsViewModel)
    viewModelOf(::LibraryPlaylistsViewModel)
    viewModelOf(::LibraryMixViewModel)
}

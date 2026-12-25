package com.exe.music.di

import com.exe.music.viewmodels.LibraryAlbumsViewModel
import com.exe.music.viewmodels.LibraryArtistsViewModel
import com.exe.music.viewmodels.LibraryMixViewModel
import com.exe.music.viewmodels.LibraryPlaylistsViewModel
import com.exe.music.viewmodels.LibrarySongsViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val librarySectionsPresentationModule = module {
    viewModelOf(::LibrarySongsViewModel)
    viewModelOf(::LibraryArtistsViewModel)
    viewModelOf(::LibraryAlbumsViewModel)
    viewModelOf(::LibraryPlaylistsViewModel)
    viewModelOf(::LibraryMixViewModel)
}

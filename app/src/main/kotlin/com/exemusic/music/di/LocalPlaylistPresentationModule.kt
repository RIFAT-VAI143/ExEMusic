package com.exemusic.music.di

import com.exemusic.music.viewmodels.LocalPlaylistViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val localPlaylistPresentationModule = module {
    viewModelOf(::LocalPlaylistViewModel)
}

package com.exemusic.music.di

import com.exemusic.music.viewmodels.YouTubeBrowseViewModel
import com.exemusic.music.viewmodels.BrowseViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val browsePresentationModule = module {
    viewModelOf(::YouTubeBrowseViewModel)
    viewModelOf(::BrowseViewModel)
}

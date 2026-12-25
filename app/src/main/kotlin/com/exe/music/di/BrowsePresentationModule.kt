package com.exe.music.di

import com.exe.music.viewmodels.YouTubeBrowseViewModel
import com.exe.music.viewmodels.BrowseViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val browsePresentationModule = module {
    viewModelOf(::YouTubeBrowseViewModel)
    viewModelOf(::BrowseViewModel)
}

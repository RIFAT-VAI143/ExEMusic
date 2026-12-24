package com.exemusic.music.di

import com.exemusic.music.viewmodels.RadioStationViewModel
import com.exemusic.music.viewmodels.RadioViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val radioPresentationModule = module {
    viewModelOf(::RadioStationViewModel)
    viewModelOf(::RadioViewModel)
}

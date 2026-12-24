package com.exemusic.music.di

import com.exemusic.music.viewmodels.NewReleaseViewModel
import com.exemusic.music.viewmodels.HomeViewModel
import com.exemusic.music.history.ListenHistoryRepository
import com.exemusic.music.history.ListenHistorySettingsRepository
import com.exemusic.music.utils.SyncUtils
import com.exemusic.music.ui.screens.wrapped.WrappedAudioService
import com.exemusic.music.ui.screens.wrapped.WrappedManager
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val homePresentationModule = module {
    viewModelOf(::NewReleaseViewModel)
    viewModel {
        val koin = getKoin()
        HomeViewModel(
            context = get(),
            database = get(),
            listenHistoryRepository = ValueProvider { koin.get<ListenHistoryRepository>() },
            listenHistorySettingsRepository = ValueProvider { koin.get<ListenHistorySettingsRepository>() },
            syncUtils = ValueProvider { koin.get<SyncUtils>() },
            wrappedManager = get<WrappedManager>(),
            wrappedAudioService = get<WrappedAudioService>(),
        )
    }
}

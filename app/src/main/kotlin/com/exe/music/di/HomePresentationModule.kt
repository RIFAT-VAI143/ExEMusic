package com.exe.music.di

import com.exe.music.viewmodels.NewReleaseViewModel
import com.exe.music.viewmodels.HomeViewModel
import com.exe.music.history.ListenHistoryRepository
import com.exe.music.history.ListenHistorySettingsRepository
import com.exe.music.utils.SyncUtils
import com.exe.music.ui.screens.wrapped.WrappedAudioService
import com.exe.music.ui.screens.wrapped.WrappedManager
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

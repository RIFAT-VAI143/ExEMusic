package com.exe.music.di

import com.exe.music.ui.screens.search.AppleSearchViewModel
import com.exe.music.ui.screens.search.suggestions.SuggestionsViewModel
import com.exe.music.viewmodels.MoodAndGenresViewModel
import com.exe.music.viewmodels.OnlineSearchViewModel
import com.exe.music.viewmodels.OnlineSearchSuggestionViewModel
import com.exe.music.viewmodels.ExploreViewModel
import com.exe.music.viewmodels.LocalSearchViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val searchPresentationModule = module {
    viewModelOf(::AppleSearchViewModel)
    viewModelOf(::SuggestionsViewModel)
    viewModelOf(::MoodAndGenresViewModel)
    viewModelOf(::OnlineSearchViewModel)
    viewModelOf(::OnlineSearchSuggestionViewModel)
    viewModelOf(::ExploreViewModel)
    viewModelOf(::LocalSearchViewModel)
}

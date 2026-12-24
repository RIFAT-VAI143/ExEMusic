package com.exemusic.music.di

import com.exemusic.music.ui.screens.search.AppleSearchViewModel
import com.exemusic.music.ui.screens.search.suggestions.SuggestionsViewModel
import com.exemusic.music.viewmodels.MoodAndGenresViewModel
import com.exemusic.music.viewmodels.OnlineSearchViewModel
import com.exemusic.music.viewmodels.OnlineSearchSuggestionViewModel
import com.exemusic.music.viewmodels.ExploreViewModel
import com.exemusic.music.viewmodels.LocalSearchViewModel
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

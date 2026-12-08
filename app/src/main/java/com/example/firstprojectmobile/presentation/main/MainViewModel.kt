package com.example.firstprojectmobile.presentation.main

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.firstprojectmobile.domain.usecase.GetHomeMoviesUseCase
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

class MainViewModel(
    getHomeMoviesUseCase: GetHomeMoviesUseCase
) : ViewModel() {

    val featuredMovieId: StateFlow<Int?> = getHomeMoviesUseCase.observeMovies()
        .map { movies ->
            movies.firstOrNull { it.isPopular }?.id ?: movies.firstOrNull()?.id
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), null)
}

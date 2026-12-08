package com.example.firstprojectmobile.presentation.downloads

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.firstprojectmobile.domain.model.Movie
import com.example.firstprojectmobile.domain.usecase.ToggleFavoriteUseCase
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn

data class DownloadsUiState(
    val favoriteMovies: List<Movie> = emptyList(),
    val isEmpty: Boolean = false
)

class DownloadsViewModel(
    toggleFavoriteUseCase: ToggleFavoriteUseCase
) : ViewModel() {

    val uiState: StateFlow<DownloadsUiState> = toggleFavoriteUseCase.observeFavorites()
        .map { favorites ->
            DownloadsUiState(
                favoriteMovies = favorites,
                isEmpty = favorites.isEmpty()
            )
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), DownloadsUiState())
}

package com.example.firstprojectmobile.presentation.detail

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.firstprojectmobile.domain.model.Movie
import com.example.firstprojectmobile.domain.usecase.GetMovieDetailUseCase
import com.example.firstprojectmobile.domain.usecase.ToggleFavoriteUseCase
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class DetailUiState(
    val isLoading: Boolean = true,
    val movie: Movie? = null
)

sealed interface DetailUiEvent {
    data class ShowMessage(val message: String) : DetailUiEvent
    data class OpenTrailer(val youtubeKey: String) : DetailUiEvent
    data class ShareMovie(val title: String, val synopsis: String) : DetailUiEvent
}

class DetailViewModel(
    private val movieId: Int,
    private val getMovieDetailUseCase: GetMovieDetailUseCase,
    private val toggleFavoriteUseCase: ToggleFavoriteUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(DetailUiState())
    val uiState: StateFlow<DetailUiState> = _uiState.asStateFlow()

    private val _events = MutableSharedFlow<DetailUiEvent>()
    val events: SharedFlow<DetailUiEvent> = _events.asSharedFlow()

    init {
        loadDetails()
    }

    fun loadDetails() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true) }
            getMovieDetailUseCase(movieId)
                .onSuccess { movie ->
                    _uiState.update { it.copy(isLoading = false, movie = movie) }
                }
                .onFailure { error ->
                    _uiState.update { it.copy(isLoading = false) }
                    _events.emit(DetailUiEvent.ShowMessage(error.message ?: "Failed to load details"))
                }
        }
    }

    fun onFavoriteClicked() {
        viewModelScope.launch {
            val isFavorite = toggleFavoriteUseCase(movieId)
            _uiState.update { state ->
                state.copy(movie = state.movie?.copy(isFavorite = isFavorite))
            }
            val msg = if (isFavorite) "Added to favorites" else "Removed from favorites"
            _events.emit(DetailUiEvent.ShowMessage(msg))
        }
    }

    fun onPlayTrailerClicked() {
        viewModelScope.launch {
            val key = _uiState.value.movie?.trailerKey
            if (!key.isNullOrBlank()) {
                _events.emit(DetailUiEvent.OpenTrailer(key))
            } else {
                _events.emit(DetailUiEvent.ShowMessage("No trailer available"))
            }
        }
    }

    fun onShareClicked() {
        viewModelScope.launch {
            val movie = _uiState.value.movie ?: return@launch
            _events.emit(DetailUiEvent.ShareMovie(movie.title, movie.synopsis))
        }
    }
}

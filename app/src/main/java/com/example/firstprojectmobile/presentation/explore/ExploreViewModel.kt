package com.example.firstprojectmobile.presentation.explore

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.firstprojectmobile.domain.model.Movie
import com.example.firstprojectmobile.domain.usecase.GetHomeMoviesUseCase
import com.example.firstprojectmobile.domain.usecase.GetTopRatedMoviesUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class ExploreUiState(
    val isLoading: Boolean = false,
    val categories: List<String> = listOf("All"),
    val selectedCategory: String = "All",
    val movies: List<Movie> = emptyList(),
    val errorMessage: String? = null
)

class ExploreViewModel(
    private val getTopRatedMoviesUseCase: GetTopRatedMoviesUseCase,
    private val getHomeMoviesUseCase: GetHomeMoviesUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(ExploreUiState(isLoading = true))
    val uiState: StateFlow<ExploreUiState> = _uiState.asStateFlow()

    private var allTopRated: List<Movie> = emptyList()

    init {
        loadTopRatedMovies()
    }

    fun loadTopRatedMovies() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null) }

            getHomeMoviesUseCase.loadGenres().onSuccess { genres ->
                _uiState.update { it.copy(categories = genres) }
            }

            getTopRatedMoviesUseCase()
                .onSuccess { movies ->
                    allTopRated = movies
                    val category = _uiState.value.selectedCategory
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            movies = getHomeMoviesUseCase.filterMovies(allTopRated, category)
                        )
                    }
                }
                .onFailure { error ->
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            errorMessage = error.message ?: "Failed to load top-rated movies"
                        )
                    }
                }
        }
    }

    fun onCategorySelected(category: String) {
        _uiState.update {
            it.copy(
                selectedCategory = category,
                movies = getHomeMoviesUseCase.filterMovies(allTopRated, category)
            )
        }
    }
}

package com.example.firstprojectmobile.presentation.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.firstprojectmobile.domain.model.Movie
import com.example.firstprojectmobile.domain.usecase.GetHomeMoviesUseCase
import com.example.firstprojectmobile.domain.usecase.SearchMoviesUseCase
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class HomeUiState(
    val isLoading: Boolean = false,
    val carouselMovies: List<Movie> = emptyList(),
    val categories: List<String> = listOf("All"),
    val selectedCategory: String = "All",
    val searchQuery: String = "",
    val movies: List<Movie> = emptyList(),
    val errorMessage: String? = null
)

class HomeViewModel(
    private val getHomeMoviesUseCase: GetHomeMoviesUseCase,
    private val searchMoviesUseCase: SearchMoviesUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(HomeUiState(isLoading = true))
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    private var allHomeMovies: List<Movie> = emptyList()
    private var searchResults: List<Movie>? = null
    private var searchJob: Job? = null

    init {
        observeMovies()
        loadInitialData()
    }

    private fun observeMovies() {
        viewModelScope.launch {
            getHomeMoviesUseCase.observeMovies().collect { movies ->
                allHomeMovies = movies
                updateFilteredList()
            }
        }
    }

    fun loadInitialData() {
        viewModelScope.launch {
            _uiState.update { it.copy(isLoading = true, errorMessage = null) }

            getHomeMoviesUseCase.loadGenres().onSuccess { genres ->
                _uiState.update { it.copy(categories = genres) }
            }

            getHomeMoviesUseCase.loadMovies()
                .onSuccess {
                    _uiState.update { it.copy(isLoading = false) }
                }
                .onFailure { error ->
                    _uiState.update {
                        it.copy(
                            isLoading = false,
                            errorMessage = error.message ?: "Failed to load movies"
                        )
                    }
                }
        }
    }

    fun onCategorySelected(category: String) {
        _uiState.update { it.copy(selectedCategory = category) }
        updateFilteredList()
    }

    fun onSearchQueryChanged(query: String) {
        _uiState.update { it.copy(searchQuery = query) }
        searchJob?.cancel()

        if (query.isBlank()) {
            searchResults = null
            updateFilteredList()
            return
        }

        searchJob = viewModelScope.launch {
            delay(350) // wait briefly while typing
            searchMoviesUseCase(query)
                .onSuccess { results ->
                    searchResults = results
                    updateFilteredList()
                }
                .onFailure { error ->
                    _uiState.update { it.copy(errorMessage = error.message ?: "Search failed") }
                }
        }
    }

    fun clearError() {
        _uiState.update { it.copy(errorMessage = null) }
    }

    private fun updateFilteredList() {
        val state = _uiState.value
        val carousel = allHomeMovies.filter { it.isPopular }.ifEmpty { allHomeMovies }.take(5)
        val source = searchResults ?: allHomeMovies.filter { it.isNowPlaying }.ifEmpty { allHomeMovies }
        val filtered = getHomeMoviesUseCase.filterMovies(source, state.selectedCategory)

        _uiState.update {
            it.copy(
                carouselMovies = carousel,
                movies = filtered
            )
        }
    }
}

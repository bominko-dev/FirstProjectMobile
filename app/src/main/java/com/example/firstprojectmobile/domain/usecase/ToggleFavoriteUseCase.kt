package com.example.firstprojectmobile.domain.usecase

import com.example.firstprojectmobile.domain.model.Movie
import com.example.firstprojectmobile.domain.repository.MovieRepository
import kotlinx.coroutines.flow.Flow

class ToggleFavoriteUseCase(private val repository: MovieRepository) {
    fun observeFavorites(): Flow<List<Movie>> = repository.observeFavorites()

    suspend operator fun invoke(movieId: Int): Boolean = repository.toggleFavorite(movieId)
}

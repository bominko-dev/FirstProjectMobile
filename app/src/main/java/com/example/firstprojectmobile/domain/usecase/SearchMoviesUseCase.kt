package com.example.firstprojectmobile.domain.usecase

import com.example.firstprojectmobile.domain.model.Movie
import com.example.firstprojectmobile.domain.repository.MovieRepository

class SearchMoviesUseCase(private val repository: MovieRepository) {
    suspend operator fun invoke(query: String): Result<List<Movie>> {
        val cleanQuery = query.trim()
        return if (cleanQuery.isEmpty()) {
            repository.getHomeMovies()
        } else {
            repository.searchMovies(cleanQuery)
        }
    }
}

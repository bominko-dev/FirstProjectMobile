package com.example.firstprojectmobile.domain.usecase

import com.example.firstprojectmobile.domain.model.Movie
import com.example.firstprojectmobile.domain.repository.MovieRepository
import kotlinx.coroutines.flow.Flow

class GetHomeMoviesUseCase(private val repository: MovieRepository) {

    fun observeMovies(): Flow<List<Movie>> = repository.observeMovies()

    suspend fun loadMovies(): Result<List<Movie>> = repository.getHomeMovies()

    suspend fun loadGenres(): Result<List<String>> = repository.getGenres()

    fun filterMovies(movies: List<Movie>, category: String, query: String = ""): List<Movie> {
        val cleanQuery = query.trim()
        return movies.filter { movie ->
            val matchCategory = category == "All" ||
                movie.genres.any { it.equals(category, ignoreCase = true) }
            val matchQuery = cleanQuery.isEmpty() ||
                movie.title.contains(cleanQuery, ignoreCase = true)
            matchCategory && matchQuery
        }
    }
}

package com.example.firstprojectmobile.domain.repository

import com.example.firstprojectmobile.domain.model.Movie
import kotlinx.coroutines.flow.Flow

interface MovieRepository {
    fun observeMovies(): Flow<List<Movie>>
    fun observeFavorites(): Flow<List<Movie>>

    suspend fun getHomeMovies(): Result<List<Movie>>
    suspend fun getTopRatedMovies(): Result<List<Movie>>
    suspend fun searchMovies(query: String): Result<List<Movie>>
    suspend fun getMovieDetail(movieId: Int): Result<Movie>
    suspend fun getGenres(): Result<List<String>>
    suspend fun toggleFavorite(movieId: Int): Boolean
}

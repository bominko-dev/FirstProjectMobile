package com.example.firstprojectmobile.domain.usecase

import com.example.firstprojectmobile.domain.model.Movie
import com.example.firstprojectmobile.domain.repository.MovieRepository

class GetTopRatedMoviesUseCase(private val repository: MovieRepository) {
    suspend operator fun invoke(): Result<List<Movie>> = repository.getTopRatedMovies()
}

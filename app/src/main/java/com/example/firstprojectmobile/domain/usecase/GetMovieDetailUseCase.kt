package com.example.firstprojectmobile.domain.usecase

import com.example.firstprojectmobile.domain.model.Movie
import com.example.firstprojectmobile.domain.repository.MovieRepository

class GetMovieDetailUseCase(private val repository: MovieRepository) {
    suspend operator fun invoke(movieId: Int): Result<Movie> = repository.getMovieDetail(movieId)
}

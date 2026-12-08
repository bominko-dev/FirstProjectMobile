package com.example.firstprojectmobile.data.repository

import com.example.firstprojectmobile.data.remote.GenreDto
import com.example.firstprojectmobile.data.remote.GenreListResponseDto
import com.example.firstprojectmobile.data.remote.MovieDetailDto
import com.example.firstprojectmobile.data.remote.MovieDto
import com.example.firstprojectmobile.data.remote.MovieListResponseDto
import com.example.firstprojectmobile.data.remote.TmdbApiService
import com.example.firstprojectmobile.data.remote.CreditsResponseDto
import com.example.firstprojectmobile.data.remote.VideosResponseDto
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class MovieRepositoryImplTest {

    // Simple fake API so we can test Repository without real internet
    private val fakeApi = object : TmdbApiService {
        override suspend fun getNowPlayingMovies(apiKey: String, language: String, page: Int) =
            MovieListResponseDto(listOf(MovieDto(id = 10, title = "Sample Movie")))

        override suspend fun getPopularMovies(apiKey: String, language: String, page: Int) =
            MovieListResponseDto()

        override suspend fun getTopRatedMovies(apiKey: String, language: String, page: Int) =
            MovieListResponseDto()

        override suspend fun searchMovies(query: String, apiKey: String, includeAdult: Boolean, language: String, page: Int) =
            MovieListResponseDto()

        override suspend fun getMovieGenres(apiKey: String, language: String) =
            GenreListResponseDto(listOf(GenreDto(28, "Action")))

        override suspend fun getMovieDetails(movieId: Int, apiKey: String, language: String) =
            MovieDetailDto(id = movieId, title = "Sample Movie")

        override suspend fun getMovieCredits(movieId: Int, apiKey: String, language: String) =
            CreditsResponseDto()

        override suspend fun getMovieVideos(movieId: Int, apiKey: String, language: String) =
            VideosResponseDto()
    }

    @Test
    fun `getHomeMovies returns mapped list and toggleFavorite works`() = runTest {
        val repository = MovieRepositoryImpl(fakeApi)

        val result = repository.getHomeMovies()
        assertTrue(result.isSuccess)
        assertEquals(1, result.getOrNull()?.size)

        assertTrue(repository.toggleFavorite(10))
        assertFalse(repository.toggleFavorite(10))
    }
}

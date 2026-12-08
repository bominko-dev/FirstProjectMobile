package com.example.firstprojectmobile.data.repository

import com.example.firstprojectmobile.data.mapper.MovieMapper
import com.example.firstprojectmobile.data.remote.TmdbApiService
import com.example.firstprojectmobile.domain.model.Movie
import com.example.firstprojectmobile.domain.repository.MovieRepository
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.async
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.update

class MovieRepositoryImpl(
    private val apiService: TmdbApiService
) : MovieRepository {

    private val moviesFlow = MutableStateFlow<List<Movie>>(emptyList())
    private val favoriteIdsFlow = MutableStateFlow<Set<Int>>(emptySet())
    private var genreMap: Map<Int, String> = emptyMap()

    override fun observeMovies(): Flow<List<Movie>> =
        combine(moviesFlow, favoriteIdsFlow) { movies, favorites ->
            movies.map { it.copy(isFavorite = it.id in favorites) }
        }

    override fun observeFavorites(): Flow<List<Movie>> =
        observeMovies().map { movies -> movies.filter { it.isFavorite } }

    override suspend fun getHomeMovies(): Result<List<Movie>> = runApiCall {
        val genres = loadGenreMap()
        val favorites = favoriteIdsFlow.value

        coroutineScope {
            val nowPlayingDeferred = async { apiService.getNowPlayingMovies().results }
            val popularDeferred = async { apiService.getPopularMovies().results }

            val nowPlaying = nowPlayingDeferred.await()
            val popular = popularDeferred.await()

            val popularIds = popular.map { it.id }.toSet()
            val nowPlayingIds = nowPlaying.map { it.id }.toSet()

            val movies = (popular + nowPlaying)
                .distinctBy { it.id }
                .map { dto ->
                    MovieMapper.toDomain(
                        dto = dto,
                        genreMap = genres,
                        isFavorite = dto.id in favorites,
                        isPopular = dto.id in popularIds,
                        isNowPlaying = dto.id in nowPlayingIds
                    )
                }

            moviesFlow.value = movies
            movies
        }
    }

    override suspend fun getTopRatedMovies(): Result<List<Movie>> = runApiCall {
        val genres = loadGenreMap()
        val favorites = favoriteIdsFlow.value

        apiService.getTopRatedMovies().results
            .map { dto -> MovieMapper.toDomain(dto, genres, isFavorite = dto.id in favorites) }
            .sortedByDescending { it.rating }
    }

    override suspend fun searchMovies(query: String): Result<List<Movie>> = runApiCall {
        val genres = loadGenreMap()
        val favorites = favoriteIdsFlow.value

        apiService.searchMovies(query = query).results
            .map { dto -> MovieMapper.toDomain(dto, genres, isFavorite = dto.id in favorites) }
    }

    override suspend fun getMovieDetail(movieId: Int): Result<Movie> = runApiCall {
        val favorites = favoriteIdsFlow.value

        coroutineScope {
            val detailDeferred = async { apiService.getMovieDetails(movieId) }
            val creditsDeferred = async { runCatching { apiService.getMovieCredits(movieId) }.getOrNull() }
            val videosDeferred = async { runCatching { apiService.getMovieVideos(movieId) }.getOrNull() }

            val movie = MovieMapper.toDomain(
                detail = detailDeferred.await(),
                credits = creditsDeferred.await(),
                videos = videosDeferred.await(),
                isFavorite = movieId in favorites
            )

            // Keep movie in list so favorites screen can display it
            moviesFlow.update { current ->
                if (current.any { it.id == movie.id }) {
                    current.map { if (it.id == movie.id) movie.copy(isPopular = it.isPopular, isNowPlaying = it.isNowPlaying) else it }
                } else {
                    current + movie
                }
            }

            movie
        }
    }

    override suspend fun getGenres(): Result<List<String>> = runApiCall {
        val names = loadGenreMap().values.distinct().sorted()
        listOf("All") + names
    }

    override suspend fun toggleFavorite(movieId: Int): Boolean {
        var added = false
        favoriteIdsFlow.update { current ->
            if (movieId in current) {
                added = false
                current - movieId
            } else {
                added = true
                current + movieId
            }
        }
        return added
    }

    private suspend fun loadGenreMap(): Map<Int, String> {
        if (genreMap.isNotEmpty()) return genreMap
        val fetched = runCatching {
            apiService.getMovieGenres().genres.associate {
                it.id to MovieMapper.normalizeGenre(it.name)
            }
        }.getOrNull()

        genreMap = if (!fetched.isNullOrEmpty()) fetched else MovieMapper.defaultGenres
        return genreMap
    }

    private suspend inline fun <T> runApiCall(crossinline block: suspend () -> T): Result<T> {
        return try {
            Result.success(block())
        } catch (e: CancellationException) {
            throw e
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}

package com.example.firstprojectmobile.di

import com.example.firstprojectmobile.BuildConfig
import com.example.firstprojectmobile.data.remote.TmdbApiService
import com.example.firstprojectmobile.data.repository.MovieRepositoryImpl
import com.example.firstprojectmobile.data.repository.ReservationRepositoryImpl
import com.example.firstprojectmobile.domain.repository.MovieRepository
import com.example.firstprojectmobile.domain.repository.ReservationRepository
import com.example.firstprojectmobile.domain.usecase.BookSeatsUseCase
import com.example.firstprojectmobile.domain.usecase.GetHomeMoviesUseCase
import com.example.firstprojectmobile.domain.usecase.GetMovieDetailUseCase
import com.example.firstprojectmobile.domain.usecase.GetTopRatedMoviesUseCase
import com.example.firstprojectmobile.domain.usecase.SearchMoviesUseCase
import com.example.firstprojectmobile.domain.usecase.ToggleFavoriteUseCase
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class AppContainer {

    private val apiService: TmdbApiService by lazy {
        Retrofit.Builder()
            .baseUrl(BuildConfig.TMDB_BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(TmdbApiService::class.java)
    }

    val movieRepository: MovieRepository by lazy {
        MovieRepositoryImpl(apiService)
    }

    val reservationRepository: ReservationRepository by lazy {
        ReservationRepositoryImpl()
    }

    val getHomeMoviesUseCase by lazy { GetHomeMoviesUseCase(movieRepository) }
    val getTopRatedMoviesUseCase by lazy { GetTopRatedMoviesUseCase(movieRepository) }
    val searchMoviesUseCase by lazy { SearchMoviesUseCase(movieRepository) }
    val getMovieDetailUseCase by lazy { GetMovieDetailUseCase(movieRepository) }
    val toggleFavoriteUseCase by lazy { ToggleFavoriteUseCase(movieRepository) }
    val bookSeatsUseCase by lazy { BookSeatsUseCase(reservationRepository) }
}

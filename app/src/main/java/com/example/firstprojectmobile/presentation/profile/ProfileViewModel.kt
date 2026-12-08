package com.example.firstprojectmobile.presentation.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.firstprojectmobile.domain.usecase.BookSeatsUseCase
import com.example.firstprojectmobile.domain.usecase.GetHomeMoviesUseCase
import com.example.firstprojectmobile.domain.usecase.ToggleFavoriteUseCase
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn

data class ProfileUiState(
    val favoriteCount: Int = 0,
    val catalogMovieCount: Int = 0,
    val reservationCount: Int = 0,
    val ticketPrice: Double = 16.50
)

class ProfileViewModel(
    toggleFavoriteUseCase: ToggleFavoriteUseCase,
    getHomeMoviesUseCase: GetHomeMoviesUseCase,
    bookSeatsUseCase: BookSeatsUseCase
) : ViewModel() {

    private val pricePerSeat = bookSeatsUseCase.pricePerSeat

    val uiState: StateFlow<ProfileUiState> = combine(
        toggleFavoriteUseCase.observeFavorites(),
        getHomeMoviesUseCase.observeMovies(),
        bookSeatsUseCase.observeReservations()
    ) { favorites, movies, reservations ->
        ProfileUiState(
            favoriteCount = favorites.size,
            catalogMovieCount = movies.size,
            reservationCount = reservations.size,
            ticketPrice = pricePerSeat
        )
    }.stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5_000),
        ProfileUiState(ticketPrice = pricePerSeat)
    )
}

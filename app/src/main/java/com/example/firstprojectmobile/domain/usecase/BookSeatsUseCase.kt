package com.example.firstprojectmobile.domain.usecase

import com.example.firstprojectmobile.domain.model.Reservation
import com.example.firstprojectmobile.domain.model.Seat
import com.example.firstprojectmobile.domain.model.SeatState
import com.example.firstprojectmobile.domain.repository.ReservationRepository
import kotlinx.coroutines.flow.Flow

class BookSeatsUseCase(private val repository: ReservationRepository) {

    val pricePerSeat: Double get() = repository.pricePerSeat

    fun getDates() = repository.getShowDates()

    fun getTimes() = repository.getShowTimes()

    fun getSeats(movieId: Int, dateKey: String, showTime: String): List<Seat> =
        repository.getSeats(movieId, dateKey, showTime)

    fun observeReservations(): Flow<List<Reservation>> = repository.observeReservations()

    fun confirmBooking(
        movieId: Int,
        movieTitle: String,
        dateKey: String,
        showTime: String,
        seats: List<Seat>
    ): Result<Reservation> {
        val selected = seats.filter { it.state == SeatState.SELECTED }
        if (selected.isEmpty()) {
            return Result.failure(IllegalArgumentException("Please select at least 1 seat"))
        }
        return repository.confirmBooking(movieId, movieTitle, dateKey, showTime, selected)
    }
}

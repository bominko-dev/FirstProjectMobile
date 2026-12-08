package com.example.firstprojectmobile.domain.repository

import com.example.firstprojectmobile.domain.model.Reservation
import com.example.firstprojectmobile.domain.model.Seat
import com.example.firstprojectmobile.domain.model.ShowDate
import com.example.firstprojectmobile.domain.model.ShowTime
import kotlinx.coroutines.flow.Flow

interface ReservationRepository {
    val pricePerSeat: Double
    fun getShowDates(): List<ShowDate>
    fun getShowTimes(): List<ShowTime>
    fun getSeats(movieId: Int, dateKey: String, showTime: String): List<Seat>
    fun confirmBooking(
        movieId: Int,
        movieTitle: String,
        dateKey: String,
        showTime: String,
        selectedSeats: List<Seat>
    ): Result<Reservation>

    fun observeReservations(): Flow<List<Reservation>>
}

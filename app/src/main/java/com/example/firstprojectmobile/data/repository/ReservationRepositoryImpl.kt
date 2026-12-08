package com.example.firstprojectmobile.data.repository

import com.example.firstprojectmobile.domain.model.Reservation
import com.example.firstprojectmobile.domain.model.Seat
import com.example.firstprojectmobile.domain.model.SeatState
import com.example.firstprojectmobile.domain.model.ShowDate
import com.example.firstprojectmobile.domain.model.ShowTime
import com.example.firstprojectmobile.domain.repository.ReservationRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale
import java.util.UUID

class ReservationRepositoryImpl : ReservationRepository {

    override val pricePerSeat: Double = 16.50
    private val reservationsFlow = MutableStateFlow<List<Reservation>>(emptyList())

    override fun getShowDates(): List<ShowDate> {
        val dayFormat = SimpleDateFormat("EEE", Locale.US)
        val monthFormat = SimpleDateFormat("MMM", Locale.US)
        val keyFormat = SimpleDateFormat("yyyy-MM-dd", Locale.US)
        val calendar = Calendar.getInstance()

        return (0 until 7).map { index ->
            val date = calendar.time
            val item = ShowDate(
                dayOfWeek = dayFormat.format(date).uppercase(Locale.US),
                dayNumber = calendar.get(Calendar.DAY_OF_MONTH),
                month = monthFormat.format(date).uppercase(Locale.US),
                key = keyFormat.format(date),
                isSelected = index == 0
            )
            calendar.add(Calendar.DAY_OF_YEAR, 1)
            item
        }
    }

    override fun getShowTimes(): List<ShowTime> = listOf(
        ShowTime("10:00"),
        ShowTime("13:00", isSelected = true),
        ShowTime("14:00"),
        ShowTime("15:00"),
        ShowTime("16:30"),
        ShowTime("19:00"),
        ShowTime("21:30")
    )

    override fun getSeats(movieId: Int, dateKey: String, showTime: String): List<Seat> {
        val bookedLabels = reservationsFlow.value
            .filter { it.movieId == movieId && it.dateKey == dateKey && it.showTime == showTime }
            .flatMap { it.seatLabels }
            .toSet()

        return (0 until 7).flatMap { row ->
            (0 until 8).map { col ->
                val seat = Seat(row, col)
                val reserved = (row to col) in defaultReservedSeats || seat.label in bookedLabels
                seat.copy(state = if (reserved) SeatState.RESERVED else SeatState.AVAILABLE)
            }
        }
    }

    override fun confirmBooking(
        movieId: Int,
        movieTitle: String,
        dateKey: String,
        showTime: String,
        selectedSeats: List<Seat>
    ): Result<Reservation> {
        val reservation = Reservation(
            id = UUID.randomUUID().toString(),
            movieId = movieId,
            movieTitle = movieTitle,
            dateKey = dateKey,
            showTime = showTime,
            seatLabels = selectedSeats.map { it.label },
            totalPrice = selectedSeats.size * pricePerSeat
        )
        reservationsFlow.update { listOf(reservation) + it }
        return Result.success(reservation)
    }

    override fun observeReservations(): Flow<List<Reservation>> = reservationsFlow.asStateFlow()

    companion object {
        private val defaultReservedSeats = setOf(
            0 to 2, 0 to 5,
            1 to 1, 1 to 6,
            2 to 3, 2 to 4,
            3 to 0, 3 to 7,
            4 to 2, 4 to 5,
            5 to 1, 5 to 3, 5 to 4, 5 to 6,
            6 to 0, 6 to 7
        )
    }
}

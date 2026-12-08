package com.example.firstprojectmobile.presentation.seats

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.firstprojectmobile.domain.model.Reservation
import com.example.firstprojectmobile.domain.model.Seat
import com.example.firstprojectmobile.domain.model.SeatState
import com.example.firstprojectmobile.domain.model.ShowDate
import com.example.firstprojectmobile.domain.model.ShowTime
import com.example.firstprojectmobile.domain.usecase.BookSeatsUseCase
import com.example.firstprojectmobile.domain.usecase.GetMovieDetailUseCase
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

data class SeatSelectionUiState(
    val movieTitle: String = "",
    val dates: List<ShowDate> = emptyList(),
    val times: List<ShowTime> = emptyList(),
    val selectedDate: ShowDate? = null,
    val selectedTime: ShowTime? = null,
    val seats: List<Seat> = emptyList(),
    val pricePerSeat: Double = 16.50,
    val selectedCount: Int = 0,
    val totalPrice: Double = 0.0
)

sealed interface SeatSelectionUiEvent {
    data class ShowMessage(val message: String) : SeatSelectionUiEvent
    data class ReservationConfirmed(val reservation: Reservation) : SeatSelectionUiEvent
}

class SeatSelectionViewModel(
    private val movieId: Int,
    private val bookSeatsUseCase: BookSeatsUseCase,
    private val getMovieDetailUseCase: GetMovieDetailUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(SeatSelectionUiState())
    val uiState: StateFlow<SeatSelectionUiState> = _uiState.asStateFlow()

    private val _events = MutableSharedFlow<SeatSelectionUiEvent>()
    val events: SharedFlow<SeatSelectionUiEvent> = _events.asSharedFlow()

    init {
        val dates = bookSeatsUseCase.getDates()
        val times = bookSeatsUseCase.getTimes()
        val initialDate = dates.firstOrNull { it.isSelected } ?: dates.firstOrNull()
        val initialTime = times.firstOrNull { it.isSelected } ?: times.firstOrNull()

        _uiState.value = SeatSelectionUiState(
            dates = dates,
            times = times,
            selectedDate = initialDate,
            selectedTime = initialTime,
            pricePerSeat = bookSeatsUseCase.pricePerSeat
        )

        loadMovieTitle()
        refreshSeats()
    }

    private fun loadMovieTitle() {
        viewModelScope.launch {
            getMovieDetailUseCase(movieId).onSuccess { movie ->
                _uiState.update { it.copy(movieTitle = movie.title) }
            }
        }
    }

    private fun refreshSeats() {
        val date = _uiState.value.selectedDate ?: return
        val time = _uiState.value.selectedTime ?: return
        val seats = bookSeatsUseCase.getSeats(movieId, date.key, time.time)
        _uiState.update { it.copy(seats = seats, selectedCount = 0, totalPrice = 0.0) }
    }

    fun onDateSelected(date: ShowDate) {
        _uiState.update { state ->
            state.copy(
                dates = state.dates.map { it.copy(isSelected = it.key == date.key) },
                selectedDate = date
            )
        }
        refreshSeats()
    }

    fun onTimeSelected(time: ShowTime) {
        _uiState.update { state ->
            state.copy(
                times = state.times.map { it.copy(isSelected = it.time == time.time) },
                selectedTime = time
            )
        }
        refreshSeats()
    }

    fun onSeatClicked(seat: Seat) {
        if (seat.state == SeatState.RESERVED) return
        _uiState.update { state ->
            val updatedSeats = state.seats.map { item ->
                if (item.row == seat.row && item.col == seat.col) {
                    val next = if (item.state == SeatState.AVAILABLE) SeatState.SELECTED else SeatState.AVAILABLE
                    item.copy(state = next)
                } else {
                    item
                }
            }
            val count = updatedSeats.count { it.state == SeatState.SELECTED }
            state.copy(
                seats = updatedSeats,
                selectedCount = count,
                totalPrice = count * state.pricePerSeat
            )
        }
    }

    fun onConfirmBooking() {
        val state = _uiState.value
        val date = state.selectedDate ?: return
        val time = state.selectedTime ?: return

        viewModelScope.launch {
            bookSeatsUseCase.confirmBooking(
                movieId = movieId,
                movieTitle = state.movieTitle.ifBlank { "Movie #$movieId" },
                dateKey = date.key,
                showTime = time.time,
                seats = state.seats
            ).onSuccess { reservation ->
                _events.emit(SeatSelectionUiEvent.ReservationConfirmed(reservation))
                refreshSeats()
            }.onFailure { error ->
                _events.emit(SeatSelectionUiEvent.ShowMessage(error.message ?: "Booking failed"))
            }
        }
    }
}

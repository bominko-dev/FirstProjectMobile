package com.example.firstprojectmobile.domain.model

data class Seat(
    val row: Int,
    val col: Int,
    val state: SeatState = SeatState.AVAILABLE
) {
    val label: String
        get() = "${('A' + row)}${col + 1}"
}

enum class SeatState {
    AVAILABLE,
    RESERVED,
    SELECTED
}

data class ShowDate(
    val dayOfWeek: String,
    val dayNumber: Int,
    val month: String,
    val key: String,
    val isSelected: Boolean = false
)

data class ShowTime(
    val time: String,
    val isSelected: Boolean = false
)

data class Reservation(
    val id: String,
    val movieId: Int,
    val movieTitle: String,
    val dateKey: String,
    val showTime: String,
    val seatLabels: List<String>,
    val totalPrice: Double
)

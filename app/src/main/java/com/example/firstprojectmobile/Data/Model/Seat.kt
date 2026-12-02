package com.example.firstprojectmobile.Data.Model

data class Seat(
    val row: Int,
    val col: Int,
    var state: SeatState = SeatState.AVAILABLE
)

enum class SeatState{
    AVAILABLE,
    RESERVED,
    SELECTED


}

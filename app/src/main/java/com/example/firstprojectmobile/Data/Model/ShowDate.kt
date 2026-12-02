package com.example.firstprojectmobile.Data.Model

data class ShowDate
    (
            val dayOfWeek : String,
            val dayNumber: Int,
            val month : String,
            var isSelected : Boolean = false
            )

data class ShowTime(
    val showTime: String,
    var isSelected: Boolean = false
) {
    val time: String get() = showTime
}
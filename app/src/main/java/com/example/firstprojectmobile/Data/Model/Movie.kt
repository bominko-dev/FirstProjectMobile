package com.example.firstprojectmobile.Data.Model

data class Movie(
    val id: Int,
    val title: String,
    val genre: String,
    val genres: List<String> = listOf(genre),
    val rating: Float,
    val duration: String,
    val year: Int,
    val synopsis: String,
    val posterRes: Int,
    val cast: List<Cast> = emptyList(),
    var isFavorite: Boolean = false
)
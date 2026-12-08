package com.example.firstprojectmobile.domain.model

data class Movie(
    val id: Int,
    val title: String,
    val genre: String,
    val genres: List<String>,
    val rating: Float,
    val duration: String,
    val year: Int,
    val synopsis: String,
    val posterUrl: String?,
    val backdropUrl: String? = null,
    val cast: List<CastMember> = emptyList(),
    val trailerKey: String? = null,
    val isFavorite: Boolean = false,
    val isPopular: Boolean = false,
    val isNowPlaying: Boolean = false
)

data class CastMember(
    val id: Int,
    val name: String,
    val role: String,
    val profileUrl: String?
)

data class Genre(
    val id: Int,
    val name: String
)

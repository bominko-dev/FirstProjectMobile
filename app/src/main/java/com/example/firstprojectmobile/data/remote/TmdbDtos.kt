package com.example.firstprojectmobile.data.remote

import com.google.gson.annotations.SerializedName

data class MovieListResponseDto(
    @SerializedName("results") val results: List<MovieDto> = emptyList()
)

data class MovieDto(
    @SerializedName("id") val id: Int,
    @SerializedName("title") val title: String? = null,
    @SerializedName("overview") val overview: String? = null,
    @SerializedName("poster_path") val posterPath: String? = null,
    @SerializedName("backdrop_path") val backdropPath: String? = null,
    @SerializedName("release_date") val releaseDate: String? = null,
    @SerializedName("vote_average") val voteAverage: Double? = null,
    @SerializedName("genre_ids") val genreIds: List<Int> = emptyList()
)

data class MovieDetailDto(
    @SerializedName("id") val id: Int,
    @SerializedName("title") val title: String? = null,
    @SerializedName("overview") val overview: String? = null,
    @SerializedName("poster_path") val posterPath: String? = null,
    @SerializedName("backdrop_path") val backdropPath: String? = null,
    @SerializedName("release_date") val releaseDate: String? = null,
    @SerializedName("vote_average") val voteAverage: Double? = null,
    @SerializedName("runtime") val runtime: Int? = null,
    @SerializedName("genres") val genres: List<GenreDto> = emptyList()
)

data class GenreListResponseDto(
    @SerializedName("genres") val genres: List<GenreDto> = emptyList()
)

data class GenreDto(
    @SerializedName("id") val id: Int,
    @SerializedName("name") val name: String
)

data class CreditsResponseDto(
    @SerializedName("cast") val cast: List<CastMemberDto> = emptyList()
)

data class CastMemberDto(
    @SerializedName("id") val id: Int,
    @SerializedName("name") val name: String? = null,
    @SerializedName("character") val character: String? = null,
    @SerializedName("profile_path") val profilePath: String? = null,
    @SerializedName("order") val order: Int = Int.MAX_VALUE
)

data class VideosResponseDto(
    @SerializedName("results") val results: List<VideoDto> = emptyList()
)

data class VideoDto(
    @SerializedName("key") val key: String? = null,
    @SerializedName("site") val site: String? = null,
    @SerializedName("type") val type: String? = null
)

package com.example.firstprojectmobile.data.mapper

import com.example.firstprojectmobile.BuildConfig
import com.example.firstprojectmobile.data.remote.CastMemberDto
import com.example.firstprojectmobile.data.remote.CreditsResponseDto
import com.example.firstprojectmobile.data.remote.MovieDetailDto
import com.example.firstprojectmobile.data.remote.MovieDto
import com.example.firstprojectmobile.data.remote.VideosResponseDto
import com.example.firstprojectmobile.domain.model.CastMember
import com.example.firstprojectmobile.domain.model.Movie

object MovieMapper {

    val defaultGenres: Map<Int, String> = mapOf(
        28 to "Action",
        12 to "Adventure",
        16 to "Animation",
        35 to "Comedy",
        18 to "Drama",
        27 to "Horror",
        10749 to "Romance",
        878 to "Sci-Fi",
        53 to "Thriller"
    )

    fun toDomain(
        dto: MovieDto,
        genreMap: Map<Int, String> = defaultGenres,
        isFavorite: Boolean = false,
        isPopular: Boolean = false,
        isNowPlaying: Boolean = false
    ): Movie {
        val genres = dto.genreIds
            .mapNotNull { genreMap[it] ?: defaultGenres[it] }
            .map(::normalizeGenre)
            .distinct()
            .ifEmpty { listOf("Movie") }

        return Movie(
            id = dto.id,
            title = dto.title.orEmpty().ifBlank { "Untitled" },
            genre = genres.first(),
            genres = genres,
            rating = (dto.voteAverage ?: 0.0).toFloat(),
            duration = "N/A",
            year = extractYear(dto.releaseDate),
            synopsis = dto.overview.orEmpty().ifBlank { "No synopsis available." },
            posterUrl = buildImageUrl("w500", dto.posterPath),
            backdropUrl = buildImageUrl("w780", dto.backdropPath),
            isFavorite = isFavorite,
            isPopular = isPopular,
            isNowPlaying = isNowPlaying
        )
    }

    fun toDomain(
        detail: MovieDetailDto,
        credits: CreditsResponseDto? = null,
        videos: VideosResponseDto? = null,
        isFavorite: Boolean = false
    ): Movie {
        val genres = detail.genres
            .map { normalizeGenre(it.name) }
            .distinct()
            .ifEmpty { listOf("Movie") }

        val cast = credits?.cast
            ?.sortedBy { it.order }
            ?.take(15)
            ?.map(::toCastDomain)
            .orEmpty()

        val trailerKey = videos?.results
            ?.firstOrNull {
                it.site.equals("YouTube", ignoreCase = true) &&
                    it.type.equals("Trailer", ignoreCase = true) &&
                    !it.key.isNullOrBlank()
            }?.key

        return Movie(
            id = detail.id,
            title = detail.title.orEmpty().ifBlank { "Untitled" },
            genre = genres.first(),
            genres = genres,
            rating = (detail.voteAverage ?: 0.0).toFloat(),
            duration = formatDuration(detail.runtime),
            year = extractYear(detail.releaseDate),
            synopsis = detail.overview.orEmpty().ifBlank { "No synopsis available." },
            posterUrl = buildImageUrl("w500", detail.posterPath),
            backdropUrl = buildImageUrl("w780", detail.backdropPath),
            cast = cast,
            trailerKey = trailerKey,
            isFavorite = isFavorite
        )
    }

    fun toCastDomain(dto: CastMemberDto): CastMember = CastMember(
        id = dto.id,
        name = dto.name.orEmpty().ifBlank { "Unknown" },
        role = dto.character.orEmpty().ifBlank { "Cast" },
        profileUrl = buildImageUrl("w185", dto.profilePath)
    )

    fun buildImageUrl(size: String, path: String?): String? {
        if (path.isNullOrBlank()) return null
        val cleanPath = if (path.startsWith("/")) path else "/$path"
        return "${BuildConfig.TMDB_IMAGE_BASE_URL}$size$cleanPath"
    }

    fun normalizeGenre(raw: String): String =
        if (raw.trim() == "Science Fiction") "Sci-Fi" else raw.trim().ifEmpty { "Movie" }

    fun extractYear(releaseDate: String?): Int =
        releaseDate?.take(4)?.toIntOrNull() ?: 0

    fun formatDuration(minutes: Int?): String {
        if (minutes == null || minutes <= 0) return "N/A"
        val h = minutes / 60
        val m = minutes % 60
        return when {
            h > 0 && m > 0 -> "${h}h ${m}m"
            h > 0 -> "${h}h"
            else -> "${m}m"
        }
    }
}

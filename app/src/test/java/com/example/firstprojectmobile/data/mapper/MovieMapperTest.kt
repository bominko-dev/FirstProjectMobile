package com.example.firstprojectmobile.data.mapper

import com.example.firstprojectmobile.data.remote.MovieDto
import org.junit.Assert.assertEquals
import org.junit.Test

class MovieMapperTest {

    @Test
    fun `toDomain maps MovieDto fields cleanly`() {
        val dto = MovieDto(
            id = 1,
            title = "Dune: Part Two",
            posterPath = "/poster.jpg",
            releaseDate = "2024-02-27",
            voteAverage = 8.4,
            genreIds = listOf(878)
        )

        val movie = MovieMapper.toDomain(dto)

        assertEquals("Dune: Part Two", movie.title)
        assertEquals("Sci-Fi", movie.genre)
        assertEquals(2024, movie.year)
        assertEquals(8.4f, movie.rating, 0.01f)
    }
}

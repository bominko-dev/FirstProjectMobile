package com.example.firstprojectmobile.Data.Mock

import com.example.firstprojectmobile.Data.Model.Movie
import com.example.firstprojectmobile.R
import com.example.firstprojectmobile.Data.*
import com.example.firstprojectmobile.Data.Model.Cast
import com.example.firstprojectmobile.Data.Model.Seat
import com.example.firstprojectmobile.Data.Model.SeatState
import com.example.firstprojectmobile.Data.Model.ShowDate
import com.example.firstprojectmobile.Data.Model.ShowTime

object MockData {
    val movies: List<Movie> = listOf(
        Movie(
            id = 1,
            title = "Dune: Part Two",
            genre = "Sci-Fi",
            genres = listOf("Sci-Fi", "Adventure", "Action", "Drama"),
            rating = 8.5f,
            duration = "2h 46m",
            year = 2024,
            synopsis = "Paul Atreides unites with Chani and the Fremen while seeking revenge against the conspirators who destroyed his family.",
            posterRes = R.drawable.poster_dune_part_two,
            cast = listOf(
                Cast("Timothée Chalamet", "Paul Atreides", R.drawable.actor_timothee_chalamet),
                Cast("Zendaya", "Chani", R.drawable.actor_zendaya),
                Cast("Rebecca Ferguson", "Lady Jessica", R.drawable.actor_rebecca_ferguson),
                Cast("Javier Bardem", "Stilgar", R.drawable.actor_javier_bardem)
            ),
            isFavorite = true
        ),
        Movie(
            id = 2,
            title = "The Fall Guy",
            genre = "Action",
            genres = listOf("Action", "Comedy", "Romance"),
            rating = 7.3f,
            duration = "2h 06m",
            year = 2024,
            synopsis = "A battle-scarred stuntman is drafted back into service when the star of a mega-budget studio movie goes missing.",
            posterRes = R.drawable.poster_the_fall_guy,
            cast = listOf(
                Cast("Ryan Gosling", "Colt Seavers", R.drawable.actor_ryan_gosling),
                Cast("Emily Blunt", "Jody Moreno", R.drawable.actor_emily_blunt),
                Cast("Aaron Taylor-Johnson", "Tom Ryder", R.drawable.actor_aaron_taylor_johnson),
                Cast("Hannah Waddingham", "Gail Meyer", R.drawable.actor_hannah_waddingham)
            )
        ),
        Movie(
            id = 3,
            title = "Godzilla x Kong",
            genre = "Action",
            genres = listOf("Action", "Adventure", "Sci-Fi"),
            rating = 7.1f,
            duration = "1h 55m",
            year = 2024,
            synopsis = "Two ancient titans, Godzilla and Kong, clash in an epic battle as humans unravel their intertwined origins.",
            posterRes = R.drawable.poster_godzilla_kong,
            cast = listOf(
                Cast("Rebecca Hall", "Ilene Andrews", R.drawable.actor_rebecca_hall),
                Cast("Brian Tyree Henry", "Bernie Hayes", R.drawable.actor_brian_tyree_henry),
                Cast("Dan Stevens", "Trapper", R.drawable.actor_dan_stevens),
                Cast("Kaylee Hottle", "Jia", R.drawable.actor_kaylee_hottle)
            )
        ),
        Movie(
            id = 4,
            title = "Kung Fu Panda 4",
            genre = "Comedy",
            genres = listOf("Comedy", "Action", "Adventure"),
            rating = 7.2f,
            duration = "1h 34m",
            year = 2024,
            synopsis = "Po must train a new warrior when he is chosen to become the spiritual leader of the Valley of Peace.",
            posterRes = R.drawable.poster_kung_fu_panda_4,
            cast = listOf(
                Cast("Jack Black", "Po", R.drawable.actor_jack_black),
                Cast("Awkwafina", "Zhen", R.drawable.actor_awkwafina),
                Cast("Viola Davis", "The Chameleon", R.drawable.actor_viola_davis),
                Cast("Dustin Hoffman", "Shifu", R.drawable.actor_dustin_hoffman)
            )
        ),
        Movie(
            id = 5,
            title = "Atlas",
            genre = "Sci-Fi",
            genres = listOf("Sci-Fi", "Action", "Thriller"),
            rating = 6.7f,
            duration = "1h 58m",
            year = 2024,
            synopsis = "A brilliant data analyst with a deep distrust of AI finds it may be her only hope when a mission to capture a renegade robot goes awry.",
            posterRes = R.drawable.poster_atlas,
            cast = listOf(
                Cast("Jennifer Lopez", "Atlas Shepherd", R.drawable.actor_jennifer_lopez),
                Cast("Simu Liu", "Harlan", R.drawable.actor_simu_liu),
                Cast("Sterling K. Brown", "Colonel Banks", R.drawable.actor_sterling_brown)
            )
        ),
        Movie(
            id = 6,
            title = "Bad Boys: Ride or Die",
            genre = "Action",
            genres = listOf("Action", "Comedy", "Thriller"),
            rating = 7.4f,
            duration = "1h 55m",
            year = 2024,
            synopsis = "Miami's finest detectives go on the run to clear their late captain's name when they are framed for corruption.",
            posterRes = R.drawable.poster_bad_boys,
            cast = listOf(
                Cast("Martin Lawrence", "Marcus Burnett", R.drawable.actor_martin_lawrence),
                Cast("Vanessa Hudgens", "Kelly", R.drawable.actor_vanessa_hudgens)
            )
        ),
        Movie(
            id = 7,
            title = "Fly Me to the Moon",
            genre = "Romance",
            genres = listOf("Romance", "Comedy", "Drama"),
            rating = 6.9f,
            duration = "2h 12m",
            year = 2024,
            synopsis = "Sparks fly between a marketing maven and a NASA launch director during the high-stakes Apollo 11 moon landing.",
            posterRes = R.drawable.poster_fly_me_to_the_moon,
            cast = listOf(
                Cast("Scarlett Johansson", "Kelly Jones", R.drawable.actor_scarlett_johansson),
                Cast("Channing Tatum", "Cole Davis", R.drawable.actor_channing_tatum),
                Cast("Woody Harrelson", "Moe Berkus", R.drawable.actor_woody_harrelson),
                Cast("Ray Romano", "Henry Smalls", R.drawable.actor_ray_romano)
            )
        ),
        Movie(
            id = 8,
            title = "Rebel Moon: Part Two",
            genre = "Sci-Fi",
            genres = listOf("Sci-Fi", "Action", "Adventure"),
            rating = 6.3f,
            duration = "2h 02m",
            year = 2024,
            synopsis = "Kora and surviving warriors prepare to defend Veldt alongside its people against the forces of the Motherworld.",
            posterRes = R.drawable.poster_rebel_moon,
            cast = listOf(
                Cast("Sofia Boutella", "Kora", R.drawable.actor_sofia_boutella),
                Cast("Djimon Hounsou", "Titus", R.drawable.actor_djimon_hounsou),
                Cast("Ed Skrein", "Atticus Noble", R.drawable.actor_ed_skrein),
                Cast("Michiel Huisman", "Gunnar", R.drawable.actor_michiel_huisman)
            )
        ),
        Movie(
            id = 9,
            title = "Immaculate",
            genre = "Thriller",
            genres = listOf("Thriller", "Drama"),
            rating = 6.8f,
            duration = "1h 29m",
            year = 2024,
            synopsis = "An American nun embarks on a new journey at a remote convent in the Italian countryside, only to uncover dark secrets.",
            posterRes = R.drawable.poster_immaculate,
            cast = listOf(
                Cast("Sydney Sweeney", "Cecilia", R.drawable.actor_sydney_sweeney),
                Cast("Álvaro Morte", "Father Sal Tedeschi", R.drawable.actor_alvaro_morte),
                Cast("Benedetta Porcaroli", "Sister Gwen", R.drawable.actor_benedetta_porcaroli),
                Cast("Simona Tabasco", "Sister Mary", R.drawable.actor_simona_tabasco)
            )
        ),
        Movie(
            id = 10,
            title = "Damaged",
            genre = "Thriller",
            genres = listOf("Thriller", "Drama", "Action"),
            rating = 6.2f,
            duration = "1h 37m",
            year = 2024,
            synopsis = "A Chicago detective travels to Scotland after an emerging serial killer's crimes match those he investigated years earlier.",
            posterRes = R.drawable.poster_damaged,
            cast = listOf(
                Cast("Samuel L. Jackson", "Dan Lawson", R.drawable.actor_samuel_l_jackson),
                Cast("Vincent Cassel", "Bravo", R.drawable.actor_vincent_cassel),
                Cast("Gianni Capaldi", "Glen Boyd", R.drawable.actor_gianni_capaldi),
                Cast("Laura Haddock", "Marie", R.drawable.actor_laura_haddock)
            )
        ),
        Movie(
            id = 11,
            title = "No Way Up",
            genre = "Thriller",
            genres = listOf("Thriller", "Action", "Adventure"),
            rating = 6.1f,
            duration = "1h 30m",
            year = 2024,
            synopsis = "Characters from very different backgrounds are thrown together when the plane they are travelling on crashes into the Pacific Ocean.",
            posterRes = R.drawable.poster_no_way_up,
            cast = listOf(
                Cast("Colm Meaney", "Brandon", R.drawable.actor_colm_meaney),
                Cast("Sophie McIntosh", "Ava", R.drawable.actor_sophie_mcintosh),
                Cast("Will Attenborough", "Kyle", R.drawable.actor_will_attenborough),
                Cast("Jeremias Amoore", "Jed", R.drawable.actor_jeremias_amoore)
            )
        ),
        Movie(
            id = 12,
            title = "Ordinary Angels",
            genre = "Drama",
            genres = listOf("Drama"),
            rating = 7.7f,
            duration = "1h 58m",
            year = 2024,
            synopsis = "Inspired by the true story of a hairdresser who rallies an entire community to help a widowed father save his critically ill daughter.",
            posterRes = R.drawable.poster_ordinary_angels,
            cast = listOf(
                Cast("Hilary Swank", "Sharon Stevens", R.drawable.actor_hilary_swank),
                Cast("Alan Ritchson", "Ed Schmitt", R.drawable.actor_alan_ritchson),
                Cast("Tamala Jones", "Rose", R.drawable.actor_tamala_jones)
            )
        ),
        Movie(
            id = 13,
            title = "The Three Musketeers",
            genre = "Adventure",
            genres = listOf("Adventure", "Action", "Drama"),
            rating = 7.0f,
            duration = "1h 55m",
            year = 2024,
            synopsis = "D'Artagnan is forced to join forces with Milady de Winter to save Constance, who was kidnapped before his eyes.",
            posterRes = R.drawable.poster_three_musketeers,
            cast = listOf(
                Cast("Vincent Cassel", "Athos", R.drawable.actor_vincent_cassel),
                Cast("Romain Duris", "Aramis", R.drawable.actor_romain_duris)
            )
        )
    )
    val categories = listOf("All", "Action", "Adventure", "Comedy", "Drama", "Romance", "Thriller", "Sci-Fi")
    fun generateSeats(): MutableList<Seat> {
        val reserved = setOf(
            0 to 2, 0 to 5,
            1 to 1, 1 to 6,
            2 to 3, 2 to 4,
            3 to 0, 3 to 7,
            4 to 2, 4 to 5,
            5 to 1, 5 to 3, 5 to 4, 5 to 6,
            6 to 0, 6 to 7
        )
        val seats = mutableListOf<Seat>()
        for (row in 0 until 7) {
            for (col in 0 until 8) {
                val state = if (row to col in reserved) SeatState.RESERVED else SeatState.AVAILABLE
                seats.add(Seat(row, col, state))
            }
        }
        return seats
    }
    val showDates: List<ShowDate> = listOf(
        ShowDate("MON", 24, "NOV", isSelected = true),
        ShowDate("TUE", 25, "NOV"),
        ShowDate("WED", 26, "NOV"),
        ShowDate("THU", 27, "NOV"),
        ShowDate("FRI", 28, "NOV"),
        ShowDate("SAT", 29, "NOV"),
        ShowDate("SUN", 30, "NOV")
    )
    val showTimes: List<ShowTime> = listOf(
        ShowTime("10:00"),
        ShowTime("13:00", isSelected = true),
        ShowTime("14:00"),
        ShowTime("15:00"),
        ShowTime("16:30"),
        ShowTime("19:00"),
        ShowTime("21:30")
    )
    const val PRICE_PER_SEAT = 16.50
}
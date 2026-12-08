package com.example.firstprojectmobile.presentation.profile

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import com.example.firstprojectmobile.databinding.FragmentProfileBinding
import com.example.firstprojectmobile.presentation.common.appContainer
import com.example.firstprojectmobile.presentation.common.viewModelFactory
import kotlinx.coroutines.launch
import java.util.Locale

class ProfileFragment : Fragment() {

    private var _binding: FragmentProfileBinding? = null
    private val binding get() = _binding!!

    private val viewModel: ProfileViewModel by viewModels {
        val container = appContainer
        viewModelFactory {
            ProfileViewModel(
                toggleFavoriteUseCase = container.toggleFavoriteUseCase,
                getHomeMoviesUseCase = container.getHomeMoviesUseCase,
                bookSeatsUseCase = container.bookSeatsUseCase
            )
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentProfileBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.uiState.collect { state ->
                    binding.tvStatsFavorites.text =
                        "Saved Favorites: ${state.favoriteCount}  •  Bookings: ${state.reservationCount}"
                    binding.tvStatsMovies.text = String.format(
                        Locale.US,
                        "Movies in Catalog: %d  •  Ticket Price: $%.2f",
                        state.catalogMovieCount,
                        state.ticketPrice
                    )
                }
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

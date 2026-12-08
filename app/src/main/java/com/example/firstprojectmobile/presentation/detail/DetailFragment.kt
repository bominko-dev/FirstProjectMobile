package com.example.firstprojectmobile.presentation.detail

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.firstprojectmobile.R
import com.example.firstprojectmobile.databinding.FragmentDetailBinding
import com.example.firstprojectmobile.domain.model.Movie
import com.example.firstprojectmobile.presentation.common.appContainer
import com.example.firstprojectmobile.presentation.common.loadMoviePoster
import com.example.firstprojectmobile.presentation.common.viewModelFactory
import kotlinx.coroutines.launch
import java.util.Locale

class DetailFragment : Fragment() {

    private var _binding: FragmentDetailBinding? = null
    private val binding get() = _binding!!

    private val movieId: Int by lazy {
        arguments?.getInt("movieId", 1) ?: 1
    }

    private val viewModel: DetailViewModel by viewModels {
        val container = appContainer
        viewModelFactory {
            DetailViewModel(
                movieId = movieId,
                getMovieDetailUseCase = container.getMovieDetailUseCase,
                toggleFavoriteUseCase = container.toggleFavoriteUseCase
            )
        }
    }

    private lateinit var castAdapter: CastAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupCastList()
        setupListeners()
        observeUiState()
        observeEvents()
    }

    private fun setupCastList() {
        castAdapter = CastAdapter()
        binding.rvCast.apply {
            layoutManager = LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
            adapter = castAdapter
        }
    }

    private fun setupListeners() {
        binding.btnBack.setOnClickListener {
            requireActivity().onBackPressedDispatcher.onBackPressed()
        }
        binding.btnFavorite.setOnClickListener {
            viewModel.onFavoriteClicked()
        }
        binding.btnPlay.setOnClickListener {
            viewModel.onPlayTrailerClicked()
        }
        binding.btnDownload.setOnClickListener {
            Toast.makeText(requireContext(), "Saved for offline viewing", Toast.LENGTH_SHORT).show()
        }
        binding.btnShare.setOnClickListener {
            viewModel.onShareClicked()
        }
        binding.btnReservation.setOnClickListener {
            val bundle = Bundle().apply { putInt("movieId", movieId) }
            findNavController().navigate(R.id.action_detailFragment_to_seatSelectionFragment, bundle)
        }
    }

    private fun observeUiState() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.uiState.collect { state ->
                    state.movie?.let(::bindMovieDetails)
                }
            }
        }
    }

    private fun observeEvents() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.events.collect { event ->
                    when (event) {
                        is DetailUiEvent.ShowMessage -> {
                            Toast.makeText(requireContext(), event.message, Toast.LENGTH_SHORT).show()
                        }
                        is DetailUiEvent.OpenTrailer -> {
                            val intent = Intent(
                                Intent.ACTION_VIEW,
                                Uri.parse("https://www.youtube.com/watch?v=${event.youtubeKey}")
                            )
                            runCatching { startActivity(intent) }.onFailure {
                                Toast.makeText(requireContext(), "Unable to open trailer", Toast.LENGTH_SHORT).show()
                            }
                        }
                        is DetailUiEvent.ShareMovie -> {
                            val shareIntent = Intent(Intent.ACTION_SEND).apply {
                                type = "text/plain"
                                putExtra(Intent.EXTRA_SUBJECT, event.title)
                                putExtra(Intent.EXTRA_TEXT, "${event.title}\n\n${event.synopsis}")
                            }
                            startActivity(Intent.createChooser(shareIntent, "Share ${event.title}"))
                        }
                    }
                }
            }
        }
    }

    private fun bindMovieDetails(movie: Movie) {
        binding.apply {
            ivHeroPoster.loadMoviePoster(movie.backdropUrl ?: movie.posterUrl)
            tvMovieTitle.text = movie.title
            tvRating.text = String.format(Locale.US, "%.1f", movie.rating)
            val yearText = if (movie.year > 0) movie.year.toString() else "TBA"
            tvMovieMeta.text = "${movie.genre}  •  $yearText  •  ${movie.duration}"
            tvSynopsis.text = movie.synopsis
            btnFavorite.setImageResource(
                if (movie.isFavorite) R.drawable.ic_favorite_filled else R.drawable.ic_favorite
            )
            castAdapter.submitList(movie.cast)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

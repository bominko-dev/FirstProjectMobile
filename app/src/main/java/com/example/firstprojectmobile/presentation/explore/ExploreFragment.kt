package com.example.firstprojectmobile.presentation.explore

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.firstprojectmobile.R
import com.example.firstprojectmobile.databinding.FragmentExploreBinding
import com.example.firstprojectmobile.domain.model.Movie
import com.example.firstprojectmobile.presentation.common.appContainer
import com.example.firstprojectmobile.presentation.common.viewModelFactory
import com.example.firstprojectmobile.presentation.home.CategoryAdapter
import com.example.firstprojectmobile.presentation.home.MovieAdapter
import com.google.android.material.snackbar.Snackbar
import kotlinx.coroutines.launch

class ExploreFragment : Fragment() {

    private var _binding: FragmentExploreBinding? = null
    private val binding get() = _binding!!

    private val viewModel: ExploreViewModel by viewModels {
        val container = appContainer
        viewModelFactory {
            ExploreViewModel(
                getTopRatedMoviesUseCase = container.getTopRatedMoviesUseCase,
                getHomeMoviesUseCase = container.getHomeMoviesUseCase
            )
        }
    }

    private lateinit var movieAdapter: MovieAdapter
    private lateinit var categoryAdapter: CategoryAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentExploreBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        movieAdapter = MovieAdapter { movie -> navigateToDetail(movie) }
        binding.rvExploreMovies.apply {
            adapter = movieAdapter
            layoutManager = LinearLayoutManager(requireContext())
        }

        categoryAdapter = CategoryAdapter { category ->
            viewModel.onCategorySelected(category)
        }
        binding.rvExploreCategories.apply {
            layoutManager = LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
            adapter = categoryAdapter
        }

        observeUiState()
    }

    private fun observeUiState() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.uiState.collect { state ->
                    categoryAdapter.submitCategories(state.categories, state.selectedCategory)
                    movieAdapter.submitList(state.movies)

                    state.errorMessage?.let { msg ->
                        Snackbar.make(binding.root, msg, Snackbar.LENGTH_LONG)
                            .setAction("Retry") { viewModel.loadTopRatedMovies() }
                            .show()
                    }
                }
            }
        }
    }

    private fun navigateToDetail(movie: Movie) {
        val bundle = Bundle().apply { putInt("movieId", movie.id) }
        findNavController().navigate(R.id.action_exploreFragment_to_detailFragment, bundle)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

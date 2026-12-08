package com.example.firstprojectmobile.presentation.home

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.core.content.ContextCompat
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.viewpager2.widget.ViewPager2
import com.example.firstprojectmobile.R
import com.example.firstprojectmobile.databinding.FragmentHomeBinding
import com.example.firstprojectmobile.domain.model.Movie
import com.example.firstprojectmobile.presentation.common.appContainer
import com.example.firstprojectmobile.presentation.common.viewModelFactory
import com.google.android.material.snackbar.Snackbar
import kotlinx.coroutines.launch

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    private val viewModel: HomeViewModel by viewModels {
        val container = appContainer
        viewModelFactory {
            HomeViewModel(
                getHomeMoviesUseCase = container.getHomeMoviesUseCase,
                searchMoviesUseCase = container.searchMoviesUseCase
            )
        }
    }

    private lateinit var carouselAdapter: CarouselAdapter
    private lateinit var categoryAdapter: CategoryAdapter
    private lateinit var movieAdapter: MovieAdapter
    private var lastDotCount = 0

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupCarousel()
        setupCategories()
        setupMovieList()
        setupSearch()
        setupHeaderActions()
        observeUiState()
    }

    private fun setupCarousel() {
        carouselAdapter = CarouselAdapter { movie -> navigateToDetail(movie) }
        binding.viewPager.apply {
            adapter = carouselAdapter
            offscreenPageLimit = 1
            clipChildren = false
            clipToPadding = false
            (getChildAt(0) as? RecyclerView)?.apply {
                val peekPx = resources.getDimensionPixelSize(R.dimen.vp_peek_padding)
                setPadding(peekPx, 0, peekPx, 0)
                clipToPadding = false
            }
            setPageTransformer(CarouselTransformer())
            registerOnPageChangeCallback(object : ViewPager2.OnPageChangeCallback() {
                override fun onPageSelected(position: Int) {
                    updateDotIndicator(position, lastDotCount)
                }
            })
        }
    }

    private fun buildDotIndicator(count: Int) {
        if (count == lastDotCount) return
        lastDotCount = count
        binding.layoutDots.removeAllViews()
        val dotSizePx = resources.getDimensionPixelSize(R.dimen.dot_size_active)
        val dotSpacePx = resources.getDimensionPixelSize(R.dimen.dot_spacing)
        val currentItem = binding.viewPager.currentItem
        repeat(count) { index ->
            val dot = View(requireContext()).apply {
                layoutParams = ViewGroup.MarginLayoutParams(dotSizePx, dotSizePx).also {
                    it.marginEnd = if (index < count - 1) dotSpacePx else 0
                }
                background = ContextCompat.getDrawable(
                    requireContext(),
                    if (index == currentItem) R.drawable.dot_active else R.drawable.dot_inactive
                )
            }
            binding.layoutDots.addView(dot)
        }
    }

    private fun updateDotIndicator(activeIndex: Int, count: Int) {
        for (i in 0 until count) {
            val dot = binding.layoutDots.getChildAt(i) ?: continue
            dot.background = ContextCompat.getDrawable(
                requireContext(),
                if (i == activeIndex) R.drawable.dot_active else R.drawable.dot_inactive
            )
        }
    }

    private fun setupCategories() {
        categoryAdapter = CategoryAdapter { category ->
            viewModel.onCategorySelected(category)
        }
        binding.rvCategories.apply {
            adapter = categoryAdapter
            layoutManager = LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
        }
    }

    private fun setupMovieList() {
        movieAdapter = MovieAdapter { movie -> navigateToDetail(movie) }
        binding.rvMovies.apply {
            adapter = movieAdapter
            layoutManager = LinearLayoutManager(requireContext())
            isNestedScrollingEnabled = false
        }
    }

    private fun setupSearch() {
        binding.etSearch.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) = Unit
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) = Unit
            override fun afterTextChanged(editable: Editable?) {
                val newText = editable?.toString().orEmpty()
                if (newText != viewModel.uiState.value.searchQuery) {
                    viewModel.onSearchQueryChanged(newText)
                }
            }
        })
    }

    private fun setupHeaderActions() {
        binding.ivFavoriteHeader.setOnClickListener {
            findNavController().navigate(R.id.navDownloads)
        }
    }

    private fun observeUiState() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.uiState.collect { state ->
                    carouselAdapter.submitList(state.carouselMovies)
                    buildDotIndicator(state.carouselMovies.size)
                    categoryAdapter.submitCategories(state.categories, state.selectedCategory)
                    movieAdapter.submitList(state.movies)

                    state.errorMessage?.let { message ->
                        Snackbar.make(binding.root, message, Snackbar.LENGTH_LONG)
                            .setAction("Retry") { viewModel.loadInitialData() }
                            .show()
                        viewModel.clearError()
                    }
                }
            }
        }
    }

    private fun navigateToDetail(movie: Movie) {
        val bundle = Bundle().apply { putInt("movieId", movie.id) }
        findNavController().navigate(R.id.action_homeFragment_to_detailFragment, bundle)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        lastDotCount = 0
        _binding = null
    }
}

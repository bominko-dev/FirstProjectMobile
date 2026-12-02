package com.example.firstprojectmobile.Ui.Home

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import androidx.viewpager2.widget.ViewPager2
import com.example.firstprojectmobile.Data.Mock.MockData
import com.example.firstprojectmobile.Data.Model.Movie
import com.example.firstprojectmobile.R
import com.example.firstprojectmobile.databinding.FragmentHomeBinding

class HomeFragment : Fragment() {
    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!
    private lateinit var carouselAdapter: CarouselAdapter
    private lateinit var categoryAdapter: CategoryAdapter
    private lateinit var movieAdapter: MovieAdapter
    private var selectedCategory = "All"
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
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
    }
    private fun setupCarousel() {
        val carouselMovies = MockData.movies.take(5)
        carouselAdapter = CarouselAdapter(carouselMovies) { movie -> navigateToDetail(movie) }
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
        }
        buildDotIndicator(carouselMovies.size)
        binding.viewPager.registerOnPageChangeCallback(object : ViewPager2.OnPageChangeCallback() {
            override fun onPageSelected(position: Int) {
                updateDotIndicator(position, carouselMovies.size)
            }
        })
    }
    private fun buildDotIndicator(count: Int) {
        binding.layoutDots.removeAllViews()
        val dotSizePx = resources.getDimensionPixelSize(R.dimen.dot_size_active)
        val dotSpacePx = resources.getDimensionPixelSize(R.dimen.dot_spacing)
        repeat(count) { index ->
            val dot = View(requireContext()).apply {
                layoutParams = ViewGroup.MarginLayoutParams(dotSizePx, dotSizePx).also {
                    it.marginEnd = if (index < count - 1) dotSpacePx else 0
                }
                background = resources.getDrawable(
                    if (index == 0) R.drawable.dot_active else R.drawable.dot_inactive, null
                )
            }
            binding.layoutDots.addView(dot)
        }
    }
    private fun updateDotIndicator(activeIndex: Int, count: Int) {
        for (i in 0 until count) {
            val dot = binding.layoutDots.getChildAt(i) ?: continue
            dot.background = resources.getDrawable(
                if (i == activeIndex) R.drawable.dot_active else R.drawable.dot_inactive, null
            )
        }
    }
    private fun setupCategories() {
        categoryAdapter = CategoryAdapter(MockData.categories) { category ->
            selectedCategory = category
            filterMovies(selectedCategory, binding.etSearch.text.toString())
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
        filterMovies(selectedCategory, "")
    }
    private fun setupSearch() {
        binding.etSearch.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) = Unit
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) = Unit
            override fun afterTextChanged(editable: Editable?) {
                filterMovies(selectedCategory, editable?.toString() ?: "")
            }
        })
    }
    private fun filterMovies(category: String, query: String) {
        val filtered = MockData.movies.filter { movie ->
            val matchesCategory = category == "All" ||
                    movie.genres.any { it.equals(category, ignoreCase = true) }
            val matchesQuery = query.isEmpty() || movie.title.contains(query, ignoreCase = true)
            matchesCategory && matchesQuery
        }
        movieAdapter.submitList(filtered)
    }
    private fun navigateToDetail(movie: Movie) {
        val bundle = Bundle().apply { putInt("movieId", movie.id) }
        findNavController().navigate(R.id.action_homeFragment_to_detailFragment, bundle)
    }
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null // Fragment view destroy ဖြစ်တဲ့အခါ memory leak မဖြစ်အောင် null ပြန်လုပ်ရပါတယ်
    }
}
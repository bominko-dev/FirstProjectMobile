package com.example.firstprojectmobile.Ui.Explore

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.firstprojectmobile.Data.Mock.MockData
import com.example.firstprojectmobile.Data.Model.Movie
import com.example.firstprojectmobile.R
import com.example.firstprojectmobile.Ui.Home.CategoryAdapter
import com.example.firstprojectmobile.Ui.Home.MovieAdapter
import com.example.firstprojectmobile.databinding.FragmentExploreBinding

class ExploreFragment : Fragment() {
    private var _binding: FragmentExploreBinding? = null
    private val binding get() = _binding!!

    private lateinit var movieAdapter: MovieAdapter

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

        binding.rvExploreCategories.apply {
            layoutManager = LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
            adapter = CategoryAdapter(MockData.categories) { category ->
                filterByCategory(category)
            }
        }

        filterByCategory("All")
    }

    private fun filterByCategory(category: String) {
        val list = MockData.movies
            .filter { movie ->
                category == "All" || movie.genres.any { it.equals(category, ignoreCase = true) }
            }
            .sortedByDescending { it.rating }
        movieAdapter.submitList(list)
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

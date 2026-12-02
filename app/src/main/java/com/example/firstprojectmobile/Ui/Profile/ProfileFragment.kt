package com.example.firstprojectmobile.Ui.Profile

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.firstprojectmobile.Data.Mock.MockData
import com.example.firstprojectmobile.databinding.FragmentProfileBinding

class ProfileFragment : Fragment() {
    private var _binding: FragmentProfileBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentProfileBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onResume() {
        super.onResume()
        val favoriteCount = MockData.movies.count { it.isFavorite }
        binding.tvStatsFavorites.text = "Saved Favorites: $favoriteCount"
        binding.tvStatsMovies.text = "Movies in Catalog: ${MockData.movies.size}  •  Ticket Price: $${String.format("%.2f", MockData.PRICE_PER_SEAT)}"
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

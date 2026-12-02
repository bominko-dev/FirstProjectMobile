package com.example.firstprojectmobile.Ui.Details



import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.firstprojectmobile.R
import com.example.firstprojectmobile.Data.Mock.MockData
import com.example.firstprojectmobile.Data.Model.Movie
import com.example.firstprojectmobile.databinding.FragmentDetailBinding
class DetailFragment : Fragment() {
    private var _binding: FragmentDetailBinding? = null
    private val binding get() = _binding!!
    private var movieId: Int = 1
    private var movie: Movie? = null
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?
    ): View {
        _binding = FragmentDetailBinding.inflate(inflater, container, false)
        return binding.root
    }
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        movieId = arguments?.getInt("movieId", 1) ?: 1
        movie = MockData.movies.find { it.id == movieId } ?: MockData.movies.first()
        bindMovieDetails()
        setupCastList()
        setupListeners()
    }
    private fun bindMovieDetails() {
        val currentMovie = movie ?: return
        binding.apply {
            ivHeroPoster.setImageResource(currentMovie.posterRes)
            tvMovieTitle.text = currentMovie.title
            tvRating.text = String.format("%.1f", currentMovie.rating)
            tvMovieMeta.text = "${currentMovie.genre}  •  ${currentMovie.year}  •  ${currentMovie.duration}"
            tvSynopsis.text = currentMovie.synopsis
            updateFavoriteIcon(currentMovie.isFavorite)
        }
    }
    private fun setupCastList() {
        val castList = movie?.cast ?: emptyList()
        binding.rvCast.apply {
            layoutManager = LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
            adapter = CastAdapter(castList)
        }
    }
    private fun setupListeners() {
        binding.btnBack.setOnClickListener {
            requireActivity().onBackPressedDispatcher.onBackPressed()
        }
        binding.btnFavorite.setOnClickListener {
            val currentMovie = movie ?: return@setOnClickListener
            currentMovie.isFavorite = !currentMovie.isFavorite
            updateFavoriteIcon(currentMovie.isFavorite)
            val msg = if (currentMovie.isFavorite) "Added to favorites" else "Removed from favorites"
            Toast.makeText(requireContext(), msg, Toast.LENGTH_SHORT).show()
        }
        binding.btnPlay.setOnClickListener {
            Toast.makeText(requireContext(), "Playing trailer...", Toast.LENGTH_SHORT).show()
        }
        binding.btnDownload.setOnClickListener {
            Toast.makeText(requireContext(), "Downloading movie...", Toast.LENGTH_SHORT).show()
        }
        binding.btnShare.setOnClickListener {
            Toast.makeText(requireContext(), "Sharing ${movie?.title}...", Toast.LENGTH_SHORT).show()
        }
        binding.btnReservation.setOnClickListener {
            val bundle = Bundle().apply { putInt("movieId", movieId) }
            findNavController().navigate(R.id.action_detailFragment_to_seatSelectionFragment, bundle)
        }
    }
    private fun updateFavoriteIcon(isFav: Boolean) {
        binding.btnFavorite.setImageResource(
            if (isFav) R.drawable.ic_favorite_filled else R.drawable.ic_favorite
        )
    }
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
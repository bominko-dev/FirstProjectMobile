package com.example.firstprojectmobile.presentation.home

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.firstprojectmobile.databinding.ItemCarouselPosterBinding
import com.example.firstprojectmobile.domain.model.Movie
import com.example.firstprojectmobile.presentation.common.loadMoviePoster

class CarouselAdapter(
    private val onMovieClick: (Movie) -> Unit
) : ListAdapter<Movie, CarouselAdapter.CarouselViewHolder>(MovieDiffCallback()) {

    inner class CarouselViewHolder(
        private val binding: ItemCarouselPosterBinding
    ) : RecyclerView.ViewHolder(binding.root) {
        fun bind(movie: Movie) {
            binding.ivCarouselPoster.loadMoviePoster(movie.posterUrl ?: movie.backdropUrl)
            binding.tvCarouselTitle.text = movie.title
            val yearText = if (movie.year > 0) movie.year.toString() else "TBA"
            binding.tvCarouselGenre.text = "${movie.genre}  •  $yearText"
            binding.root.setOnClickListener { onMovieClick(movie) }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CarouselViewHolder {
        val binding = ItemCarouselPosterBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return CarouselViewHolder(binding)
    }

    override fun onBindViewHolder(holder: CarouselViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    private class MovieDiffCallback : DiffUtil.ItemCallback<Movie>() {
        override fun areItemsTheSame(oldItem: Movie, newItem: Movie) = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: Movie, newItem: Movie) = oldItem == newItem
    }
}

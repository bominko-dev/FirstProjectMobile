package com.example.firstprojectmobile.presentation.home

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.firstprojectmobile.databinding.ItemMovieCardBinding
import com.example.firstprojectmobile.domain.model.Movie
import com.example.firstprojectmobile.presentation.common.loadMoviePoster
import java.util.Locale

class MovieAdapter(
    private val onMovieClick: (Movie) -> Unit
) : ListAdapter<Movie, MovieAdapter.MovieViewHolder>(MovieDiffCallback()) {

    inner class MovieViewHolder(
        private val binding: ItemMovieCardBinding
    ) : RecyclerView.ViewHolder(binding.root) {
        fun bind(movie: Movie) {
            binding.apply {
                ivMoviePoster.loadMoviePoster(movie.posterUrl)
                tvMovieTitle.text = movie.title
                tvMovieGenre.text = movie.genre
                tvRating.text = String.format(Locale.US, "%.1f", movie.rating)
                val yearText = if (movie.year > 0) movie.year.toString() else "TBA"
                tvMovieDuration.text = if (movie.duration != "N/A") {
                    "$yearText   •   ${movie.duration}"
                } else {
                    yearText
                }
                root.setOnClickListener { onMovieClick(movie) }
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MovieViewHolder {
        val binding = ItemMovieCardBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return MovieViewHolder(binding)
    }

    override fun onBindViewHolder(holder: MovieViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class MovieDiffCallback : DiffUtil.ItemCallback<Movie>() {
        override fun areItemsTheSame(oldItem: Movie, newItem: Movie) = oldItem.id == newItem.id
        override fun areContentsTheSame(oldItem: Movie, newItem: Movie) = oldItem == newItem
    }
}

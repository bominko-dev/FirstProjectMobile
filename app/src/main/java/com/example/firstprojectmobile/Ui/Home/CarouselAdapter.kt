package com.example.firstprojectmobile.Ui.Home
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.firstprojectmobile.databinding.ItemCarouselPosterBinding
import com.example.firstprojectmobile.Data.Model.Movie

class CarouselAdapter(
    private val movies: List<Movie>,
    private val onMovieClick: (Movie) -> Unit
) : RecyclerView.Adapter<CarouselAdapter.CarouselViewHolder>() {
    inner class CarouselViewHolder(
        private val binding: ItemCarouselPosterBinding
    ) : RecyclerView.ViewHolder(binding.root) {
        fun bind(movie: Movie) {
            binding.ivCarouselPoster.setImageResource(movie.posterRes)
            binding.tvCarouselTitle.text = movie.title
            binding.tvCarouselGenre.text = "${movie.genre}  •  ${movie.year}"
            binding.root.setOnClickListener { onMovieClick(movie) }
        }
    }
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CarouselViewHolder {
        val binding = ItemCarouselPosterBinding.inflate(
            LayoutInflater.from(parent.context), parent, false
        )
        return CarouselViewHolder(binding)
    }
    override fun onBindViewHolder(holder: CarouselViewHolder, position: Int) {
        holder.bind(movies[position])
    }
    override fun getItemCount(): Int = movies.size
}
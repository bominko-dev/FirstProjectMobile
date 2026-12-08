package com.example.firstprojectmobile.presentation.common

import android.widget.ImageView
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.bumptech.glide.Glide
import com.bumptech.glide.load.resource.drawable.DrawableTransitionOptions
import com.example.firstprojectmobile.CinemaBookApplication
import com.example.firstprojectmobile.R
import com.example.firstprojectmobile.di.AppContainer

val Fragment.appContainer: AppContainer
    get() = (requireActivity().application as CinemaBookApplication).appContainer

inline fun <reified VM : ViewModel> viewModelFactory(
    crossinline create: () -> VM
): ViewModelProvider.Factory = object : ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T = create() as T
}

fun ImageView.loadMoviePoster(url: String?) {
    Glide.with(this)
        .load(url)
        .placeholder(R.drawable.ic_poster_placeholder)
        .error(R.drawable.ic_poster_placeholder)
        .transition(DrawableTransitionOptions.withCrossFade())
        .centerCrop()
        .into(this)
}

fun ImageView.loadCastAvatar(url: String?) {
    Glide.with(this)
        .load(url)
        .placeholder(R.drawable.ic_avatar_placeholder)
        .error(R.drawable.ic_avatar_placeholder)
        .transition(DrawableTransitionOptions.withCrossFade())
        .centerCrop()
        .into(this)
}

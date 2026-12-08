package com.example.firstprojectmobile.presentation.main

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.navigation.NavController
import androidx.navigation.fragment.NavHostFragment
import androidx.navigation.ui.setupWithNavController
import com.example.firstprojectmobile.CinemaBookApplication
import com.example.firstprojectmobile.R
import com.example.firstprojectmobile.databinding.ActivityMainBinding
import com.example.firstprojectmobile.presentation.common.viewModelFactory

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var navController: NavController

    private val viewModel: MainViewModel by viewModels {
        val container = (application as CinemaBookApplication).appContainer
        viewModelFactory {
            MainViewModel(container.getHomeMoviesUseCase)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { _, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            binding.navHostFragment.setPadding(0, systemBars.top, 0, 0)
            binding.bottomNavContainer.setPadding(0, 0, 0, systemBars.bottom)
            insets
        }

        setupNavigation()
        setupBottomNavVisibility()
        setupFab()
    }

    private fun setupNavigation() {
        val navHostFragment = supportFragmentManager
            .findFragmentById(R.id.navHostFragment) as NavHostFragment
        navController = navHostFragment.navController
        binding.bottomNav.setupWithNavController(navController)
    }

    private fun setupBottomNavVisibility() {
        navController.addOnDestinationChangedListener { _, destination, _ ->
            binding.bottomNavContainer.visibility = when (destination.id) {
                R.id.detailFragment, R.id.seatSelectionFragment -> View.GONE
                else -> View.VISIBLE
            }
        }
    }

    private fun setupFab() {
        binding.fabCenterPlay.setOnClickListener {
            val featuredMovieId = viewModel.featuredMovieId.value
            if (featuredMovieId != null) {
                val bundle = Bundle().apply { putInt("movieId", featuredMovieId) }
                navController.navigate(R.id.detailFragment, bundle)
            } else {
                Toast.makeText(this, "Loading featured movies...", Toast.LENGTH_SHORT).show()
            }
        }
    }
}

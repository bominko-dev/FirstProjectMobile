package com.example.firstprojectmobile.presentation.seats

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.firstprojectmobile.databinding.FragmentSeatSelectionBinding
import com.example.firstprojectmobile.presentation.common.appContainer
import com.example.firstprojectmobile.presentation.common.viewModelFactory
import kotlinx.coroutines.launch
import java.util.Locale

class SeatSelectionFragment : Fragment() {

    private var _binding: FragmentSeatSelectionBinding? = null
    private val binding get() = _binding!!

    private val movieId: Int by lazy {
        arguments?.getInt("movieId", 1) ?: 1
    }

    private val viewModel: SeatSelectionViewModel by viewModels {
        val container = appContainer
        viewModelFactory {
            SeatSelectionViewModel(
                movieId = movieId,
                bookSeatsUseCase = container.bookSeatsUseCase,
                getMovieDetailUseCase = container.getMovieDetailUseCase
            )
        }
    }

    private lateinit var dateAdapter: DateAdapter
    private lateinit var timeAdapter: TimeAdapter
    private lateinit var leftSeatAdapter: SeatAdapter
    private lateinit var rightSeatAdapter: SeatAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentSeatSelectionBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupTopBar()
        setupDateSelector()
        setupTimeSelector()
        setupSeatGrid()
        setupConfirmButton()
        observeUiState()
        observeEvents()
    }

    private fun setupTopBar() {
        binding.btnBack.setOnClickListener {
            requireActivity().onBackPressedDispatcher.onBackPressed()
        }
        binding.btnCalendar.setOnClickListener {
            Toast.makeText(requireContext(), "Select your preferred show date below", Toast.LENGTH_SHORT).show()
        }
    }

    private fun setupDateSelector() {
        dateAdapter = DateAdapter { selectedDate ->
            viewModel.onDateSelected(selectedDate)
        }
        binding.rvDates.apply {
            layoutManager = LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
            adapter = dateAdapter
        }
    }

    private fun setupTimeSelector() {
        timeAdapter = TimeAdapter { selectedTime ->
            viewModel.onTimeSelected(selectedTime)
        }
        binding.rvTimes.apply {
            layoutManager = LinearLayoutManager(requireContext(), LinearLayoutManager.HORIZONTAL, false)
            adapter = timeAdapter
        }
    }

    private fun setupSeatGrid() {
        leftSeatAdapter = SeatAdapter { seat -> viewModel.onSeatClicked(seat) }
        rightSeatAdapter = SeatAdapter { seat -> viewModel.onSeatClicked(seat) }

        binding.rvSeatsLeft.apply {
            layoutManager = GridLayoutManager(requireContext(), 4)
            adapter = leftSeatAdapter
            isNestedScrollingEnabled = false
        }
        binding.rvSeatsRight.apply {
            layoutManager = GridLayoutManager(requireContext(), 4)
            adapter = rightSeatAdapter
            isNestedScrollingEnabled = false
        }
    }

    private fun setupConfirmButton() {
        binding.btnConfirm.setOnClickListener {
            viewModel.onConfirmBooking()
        }
    }

    private fun observeUiState() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.uiState.collect { state ->
                    dateAdapter.submitList(state.dates)
                    timeAdapter.submitList(state.times)
                    leftSeatAdapter.submitList(state.seats.filter { it.col < 4 })
                    rightSeatAdapter.submitList(state.seats.filter { it.col >= 4 })

                    val formattedPrice = String.format(Locale.US, "$%.2f", state.totalPrice)
                    binding.btnConfirm.text = if (state.selectedCount > 0) {
                        "Confirm $formattedPrice (${state.selectedCount} seats)"
                    } else {
                        "Confirm $0.00"
                    }
                }
            }
        }
    }

    private fun observeEvents() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.events.collect { event ->
                    when (event) {
                        is SeatSelectionUiEvent.ShowMessage -> {
                            Toast.makeText(requireContext(), event.message, Toast.LENGTH_SHORT).show()
                        }
                        is SeatSelectionUiEvent.ReservationConfirmed -> {
                            val r = event.reservation
                            val priceStr = String.format(Locale.US, "$%.2f", r.totalPrice)
                            val seatsStr = r.seatLabels.joinToString(", ")
                            Toast.makeText(
                                requireContext(),
                                "Booked $seatsStr for ${r.movieTitle} ($priceStr)",
                                Toast.LENGTH_LONG
                            ).show()
                        }
                    }
                }
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

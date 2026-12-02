package com.example.firstprojectmobile.Ui.Seats

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.GridLayoutManager
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.firstprojectmobile.Data.Mock.MockData
import com.example.firstprojectmobile.Data.Model.Seat
import com.example.firstprojectmobile.Data.Model.SeatState
import com.example.firstprojectmobile.databinding.FragmentSeatSelectionBinding
import java.util.Locale

/**
 * SeatSelectionFragment
 * ─────────────────────
 * Features:
 *  - Top bar with back button, screen title, and calendar icon
 *  - Horizontal Date & Showtime selectors with single selection
 *  - Screen curved indicator arc
 *  - Interactive theater seat grid divided into left and right aisles (4 cols each)
 *  - Legend row for Available (white), Reserved (dark gray), Selected (red)
 *  - Live price calculation ($16.50/seat) on bottom Confirm CTA
 */
class SeatSelectionFragment : Fragment() {

    private var _binding: FragmentSeatSelectionBinding? = null
    private val binding get() = _binding!!

    private lateinit var dateAdapter: DateAdapter
    private lateinit var timeAdapter: TimeAdapter
    private lateinit var leftSeatAdapter: SeatAdapter
    private lateinit var rightSeatAdapter: SeatAdapter

    private val allSeats: MutableList<Seat> = MockData.generateSeats()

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
        updateTotalPrice()
    }

    private fun setupTopBar() {
        binding.btnBack.setOnClickListener {
            requireActivity().onBackPressedDispatcher.onBackPressed()
        }

        binding.btnCalendar.setOnClickListener {
            Toast.makeText(requireContext(), "Opening Calendar...", Toast.LENGTH_SHORT).show()
        }
    }

    private fun setupDateSelector() {
        dateAdapter = DateAdapter(MockData.showDates) { selectedDate ->
            Toast.makeText(
                requireContext(),
                "Selected Date: ${selectedDate.dayOfWeek}, ${selectedDate.dayNumber} ${selectedDate.month}",
                Toast.LENGTH_SHORT
            ).show()
        }

        binding.rvDates.apply {
            layoutManager = LinearLayoutManager(
                requireContext(),
                LinearLayoutManager.HORIZONTAL,
                false
            )
            adapter = dateAdapter
        }
    }

    private fun setupTimeSelector() {
        timeAdapter = TimeAdapter(MockData.showTimes) { selectedTime ->
            Toast.makeText(
                requireContext(),
                "Selected Time: ${selectedTime.time}",
                Toast.LENGTH_SHORT
            ).show()
        }

        binding.rvTimes.apply {
            layoutManager = LinearLayoutManager(
                requireContext(),
                LinearLayoutManager.HORIZONTAL,
                false
            )
            adapter = timeAdapter
        }
    }

    private fun setupSeatGrid() {
        // Split the 8-column grid into left 4 columns (cols 0..3) and right 4 columns (cols 4..7)
        val leftSeats = allSeats.filter { it.col < 4 }
        val rightSeats = allSeats.filter { it.col >= 4 }

        leftSeatAdapter = SeatAdapter(leftSeats) {
            updateTotalPrice()
        }

        rightSeatAdapter = SeatAdapter(rightSeats) {
            updateTotalPrice()
        }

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

    private fun updateTotalPrice() {
        val selectedCount = allSeats.count { it.state == SeatState.SELECTED }
        val total = selectedCount * MockData.PRICE_PER_SEAT

        val formattedPrice = String.format(Locale.US, "$%.2f", total)
        binding.btnConfirm.text = if (selectedCount > 0) {
            "Confirm $formattedPrice ($selectedCount seats)"
        } else {
            "Confirm $0.00"
        }
    }

    private fun setupConfirmButton() {
        binding.btnConfirm.setOnClickListener {
            val selectedCount = allSeats.count { it.state == SeatState.SELECTED }
            if (selectedCount == 0) {
                Toast.makeText(requireContext(), "Please select at least 1 seat", Toast.LENGTH_SHORT).show()
            } else {
                val total = selectedCount * MockData.PRICE_PER_SEAT
                val priceStr = String.format(Locale.US, "$%.2f", total)
                Toast.makeText(
                    requireContext(),
                    "Success! Booked $selectedCount seats for $priceStr",
                    Toast.LENGTH_LONG
                ).show()
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}

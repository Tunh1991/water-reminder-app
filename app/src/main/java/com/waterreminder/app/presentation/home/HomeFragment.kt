package com.waterreminder.app.presentation.home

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
import androidx.navigation.fragment.findNavController
import com.waterreminder.app.R
import com.waterreminder.app.databinding.FragmentHomeBinding
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!
    private val viewModel: HomeViewModel by viewModels()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupClickListeners()
        observeUiState()
    }

    private fun setupClickListeners() {
        binding.btn100ml.setOnClickListener { viewModel.addWater(100) }
        binding.btn200ml.setOnClickListener { viewModel.addWater(200) }
        binding.btn300ml.setOnClickListener { viewModel.addWater(300) }
        binding.btnCustom.setOnClickListener {
            findNavController().navigate(R.id.action_home_to_addWater)
        }
        binding.btnHistory.setOnClickListener {
            findNavController().navigate(R.id.action_home_to_history)
        }
        binding.btnSettings.setOnClickListener {
            findNavController().navigate(R.id.action_home_to_settings)
        }
    }

    private fun observeUiState() {
        viewLifecycleOwner.lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.uiState.collect { state ->
                    renderState(state)
                }
            }
        }
    }

    private fun renderState(state: HomeUiState) {
        // Progress
        binding.progressBar.progress = state.progressPercent
        binding.tvTotalMl.text = "${state.totalMl} ml"
        binding.tvGoalMl.text = "/ ${state.goalMl} ml"
        binding.tvPercent.text = "${state.progressPercent}%"

        // Goal reached
        if (state.goalReached) {
            binding.tvGoalStatus.visibility = View.VISIBLE
            binding.tvGoalStatus.text = "🎉 Đã đạt mục tiêu hôm nay!"
        } else {
            binding.tvGoalStatus.visibility = View.GONE
        }

        // Reminder status
        binding.tvReminderStatus.text = if (state.reminderEnabled) "🔔 Nhắc nhở: Bật" else "🔕 Nhắc nhở: Tắt"

        // Loading
        binding.loadingView.visibility = if (state.isLoading) View.VISIBLE else View.GONE

        // Error
        state.errorMessage?.let {
            Toast.makeText(requireContext(), it, Toast.LENGTH_SHORT).show()
        }

        // Add success feedback
        if (state.addSuccess) {
            Toast.makeText(requireContext(), "✅ Đã ghi nhận!", Toast.LENGTH_SHORT).show()
            viewModel.clearAddSuccess()
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}


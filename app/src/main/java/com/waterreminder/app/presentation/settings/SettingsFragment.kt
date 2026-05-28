package com.waterreminder.app.presentation.settings

import android.app.TimePickerDialog
import android.os.Bundle
import android.view.*
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import com.waterreminder.app.R
import com.waterreminder.app.databinding.FragmentSettingsBinding
import com.waterreminder.app.worker.ReminderScheduler
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class SettingsFragment : Fragment() {

    private var _binding: FragmentSettingsBinding? = null
    private val binding get() = _binding!!
    private val viewModel: SettingsViewModel by viewModels()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentSettingsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnBack.setOnClickListener { findNavController().popBackStack() }
        binding.btnSave.setOnClickListener { viewModel.saveSettings() }
        binding.btnLogout.setOnClickListener { viewModel.logout() }

        binding.switchReminder.setOnCheckedChangeListener { _, isChecked ->
            viewModel.setReminderEnabled(isChecked)
            if (isChecked) {
                ReminderScheduler.schedule(requireContext(), binding.sliderInterval.value.toInt())
            } else {
                ReminderScheduler.cancel(requireContext())
            }
        }

        binding.btnStartTime.setOnClickListener { showTimePicker { time -> viewModel.setStartTime(time) } }
        binding.btnEndTime.setOnClickListener { showTimePicker { time -> viewModel.setEndTime(time) } }

        binding.sliderInterval.addOnChangeListener { _, value, _ ->
            viewModel.setReminderInterval(value.toInt())
            binding.tvIntervalLabel.text = "Nhắc mỗi ${value.toInt()} giờ"
        }

        viewLifecycleOwner.lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.uiState.collect { state ->
                    val settings = state.settings
                    if (binding.etGoal.text.toString() != settings.dailyGoalMl.toString())
                        binding.etGoal.setText(settings.dailyGoalMl.toString())
                    binding.switchReminder.isChecked = settings.reminderEnabled
                    binding.sliderInterval.value = settings.reminderIntervalHour.toFloat()
                    binding.tvIntervalLabel.text = "Nhắc mỗi ${settings.reminderIntervalHour} giờ"
                    binding.btnStartTime.text = settings.startTime
                    binding.btnEndTime.text = settings.endTime
                    binding.loadingView.visibility = if (state.isSaving) View.VISIBLE else View.GONE

                    if (state.saveSuccess) {
                        Toast.makeText(requireContext(), "✅ Đã lưu cài đặt", Toast.LENGTH_SHORT).show()
                        viewModel.clearSaveSuccess()
                    }
                    state.errorMessage?.let {
                        Toast.makeText(requireContext(), it, Toast.LENGTH_LONG).show()
                    }
                    if (state.loggedOut) {
                        findNavController().navigate(R.id.action_settings_to_onboarding)
                    }
                }
            }
        }
    }

    private fun showTimePicker(onTime: (String) -> Unit) {
        TimePickerDialog(requireContext(), { _, hour, minute ->
            onTime(String.format("%02d:%02d", hour, minute))
        }, 8, 0, true).show()
    }

    override fun onDestroyView() { super.onDestroyView(); _binding = null }
}


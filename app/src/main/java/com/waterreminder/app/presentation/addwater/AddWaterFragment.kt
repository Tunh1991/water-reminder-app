package com.waterreminder.app.presentation.addwater

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.navigation.fragment.findNavController
import com.waterreminder.app.databinding.FragmentAddWaterBinding
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.launch

@AndroidEntryPoint
class AddWaterFragment : Fragment() {

    private var _binding: FragmentAddWaterBinding? = null
    private val binding get() = _binding!!
    private val viewModel: AddWaterViewModel by viewModels()

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentAddWaterBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Preset buttons
        binding.chip100ml.setOnClickListener { binding.etAmount.setText("100") }
        binding.chip200ml.setOnClickListener { binding.etAmount.setText("200") }
        binding.chip300ml.setOnClickListener { binding.etAmount.setText("300") }
        binding.chip500ml.setOnClickListener { binding.etAmount.setText("500") }

        binding.btnSave.setOnClickListener {
            val amount = binding.etAmount.text.toString().toIntOrNull() ?: 0
            viewModel.addWater(amount)
        }

        binding.btnCancel.setOnClickListener { findNavController().popBackStack() }

        viewLifecycleOwner.lifecycleScope.launch {
            repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.uiState.collect { state ->
                    binding.loadingView.visibility = if (state.isLoading) View.VISIBLE else View.GONE
                    state.errorMessage?.let {
                        binding.tvError.text = it
                        binding.tvError.visibility = View.VISIBLE
                    } ?: run { binding.tvError.visibility = View.GONE }

                    if (state.showLargeAmountWarning) showLargeAmountDialog(state.pendingAmount)

                    if (state.success) {
                        Toast.makeText(requireContext(), "✅ Đã ghi nhận ${binding.etAmount.text}ml!", Toast.LENGTH_SHORT).show()
                        viewModel.clearSuccess()
                        findNavController().popBackStack()
                    }
                }
            }
        }
    }

    private fun showLargeAmountDialog(amount: Int) {
        AlertDialog.Builder(requireContext())
            .setTitle("Xác nhận")
            .setMessage("Bạn muốn ghi nhận ${amount}ml? Đây là lượng lớn bất thường.")
            .setPositiveButton("Xác nhận") { _, _ -> viewModel.confirmLargeAmount() }
            .setNegativeButton("Hủy") { _, _ -> viewModel.cancelLargeAmount() }
            .show()
    }

    override fun onDestroyView() { super.onDestroyView(); _binding = null }
}


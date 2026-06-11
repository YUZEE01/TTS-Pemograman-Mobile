package com.example.ttu

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import com.example.ttu.databinding.FragmentAccountBinding

class fragment_account : Fragment() {
    private var _binding: FragmentAccountBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentAccountBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        loadSavedData()
        binding.btnSimpan.setOnClickListener {
            validateAndSave()
        }
    }

    private fun loadSavedData() {
        val sharedPref = requireActivity().getSharedPreferences("user_prefs", Context.MODE_PRIVATE)
        binding.inputNama.setText(sharedPref.getString("name", ""))
        binding.inputNim.setText(sharedPref.getString("nim", ""))
        binding.inputIpk.setText(sharedPref.getString("ipk", ""))
    }

    private fun validateAndSave() {
        val nama = binding.inputNama.text.toString().trim()
        val nim = binding.inputNim.text.toString().trim()
        val ipkStr = binding.inputIpk.text.toString().trim()

        var isValid = true

        if (nama.isEmpty()) {
            binding.inputNama.error = getString(R.string.error_empty_name)
            isValid = false
        }

        if (nim.isEmpty()) {
            binding.inputNim.error = getString(R.string.error_empty_nim)
            isValid = false
        }

        if (ipkStr.isEmpty()) {
            binding.inputIpk.error = getString(R.string.error_empty_ipk)
            isValid = false
        } else {
            val ipk = ipkStr.toDoubleOrNull()
            if (ipk == null || ipk < 0.0 || ipk > 4.0) {
                binding.inputIpk.error = getString(R.string.error_invalid_ipk)
                isValid = false
            }
        }

        if (isValid) {
            val sharedPref = requireActivity().getSharedPreferences("user_prefs", Context.MODE_PRIVATE)
            with(sharedPref.edit()) {
                putString("name", nama)
                putString("nim", nim)
                putString("ipk", ipkStr)
                apply()
            }

            val intent = Intent(requireContext(), DetailAccountActivity::class.java)
            val bundle = Bundle()
            bundle.putString("EXTRA_NAMA", nama)
            bundle.putString("EXTRA_NIM", nim)
            bundle.putString("EXTRA_IPK", ipkStr)
            intent.putExtras(bundle)
            startActivity(intent)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
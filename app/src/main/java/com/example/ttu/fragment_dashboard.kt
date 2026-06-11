package com.example.ttu

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup

import android.widget.Toast
import androidx.fragment.app.Fragment
import com.google.android.material.button.MaterialButton

class fragment_dashboard : Fragment() {
    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        return inflater.inflate(R.layout.fragment_dashboard, container, false)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val btnDokumentasi: MaterialButton = view.findViewById(R.id.btn_buka_dokumentasi)
        btnDokumentasi.setOnClickListener {
            val url = "https://developer.android.com"
            val intent = Intent(Intent.ACTION_VIEW, Uri.parse(url))
            
            if (intent.resolveActivity(requireActivity().packageManager) != null) {
                startActivity(intent)
            } else {
                try {
                    startActivity(intent)
                } catch (e: Exception) {
                    Toast.makeText(context, getString(R.string.error_no_browser), Toast.LENGTH_SHORT).show()
                }
            }
        }
    }
}
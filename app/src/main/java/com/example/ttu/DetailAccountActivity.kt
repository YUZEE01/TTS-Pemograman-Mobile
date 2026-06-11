package com.example.ttu

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.ttu.databinding.ActivityDetailAccountBinding

class DetailAccountActivity : AppCompatActivity() {
    private lateinit var binding: ActivityDetailAccountBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailAccountBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val bundle = intent.extras
        if (bundle != null) {
            val nama = bundle.getString("EXTRA_NAMA") ?: ""
            val nim = bundle.getString("EXTRA_NIM") ?: ""
            val ipk = bundle.getString("EXTRA_IPK") ?: ""

            binding.tvNama.text = getString(R.string.detail_nama, nama)
            binding.tvNim.text = getString(R.string.detail_nim, nim)
            binding.tvIpk.text = getString(R.string.detail_ipk, ipk)
        }

        binding.btnBack.setOnClickListener {
            finish()
        }
    }
}
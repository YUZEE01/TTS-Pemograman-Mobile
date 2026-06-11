package com.example.ttu

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.os.LocaleListCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment
import com.example.ttu.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private var currentFragmentTag: String? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        ViewCompat.setOnApplyWindowInsetsListener(binding.root) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }


        if (savedInstanceState == null) {
            replaceFragment(fragment_dashboard(), "DASHBOARD_TAG")
        } else {

            currentFragmentTag = savedInstanceState.getString("SELECTED_FRAGMENT_TAG")
        }

        binding.bottomNavigation.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.dashboard -> {
                    replaceFragment(fragment_dashboard(), "DASHBOARD_TAG")
                    true
                }
                R.id.account -> {
                    replaceFragment(fragment_account(), "ACCOUNT_TAG")
                    true
                }
                else -> false
            }
        }

        binding.btnLanguage.setOnClickListener {
            toggleLanguage()
        }
    }


    override fun onSaveInstanceState(outState: Bundle) {
        super.onSaveInstanceState(outState)
        outState.putString("SELECTED_FRAGMENT_TAG", currentFragmentTag)
    }

    private fun toggleLanguage() {
        val currentLocale = AppCompatDelegate.getApplicationLocales()[0]?.language ?: "in"
        val newLocale = if (currentLocale == "en") "in" else "en"
        
        val appLocale: LocaleListCompat = LocaleListCompat.forLanguageTags(newLocale)
        AppCompatDelegate.setApplicationLocales(appLocale)
    }

    private fun replaceFragment(fragment: Fragment, tag: String) {

        if (currentFragmentTag == tag) return
        
        currentFragmentTag = tag
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragmentContainer, fragment, tag)
            .commit()
    }
}
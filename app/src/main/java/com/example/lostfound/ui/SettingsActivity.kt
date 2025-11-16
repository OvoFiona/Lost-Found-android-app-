package com.example.lostfound.ui

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.lostfound.databinding.ActivitySettingsBinding

class SettingsActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySettingsBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySettingsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupListeners()
    }

    private fun setupListeners() {
        // Implement settings functionality
        // This could include notifications, themes, etc.
    }
}
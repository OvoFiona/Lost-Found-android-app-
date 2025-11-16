package com.example.lostfound.ui

import android.content.Intent
import android.os.Bundle

import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.activity.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.lostfound.databinding.ActivityStudentDashboardBinding
import dagger.hilt.android.AndroidEntryPoint
import kotlinx.coroutines.flow.collectLatest
import com.example.lostfound.ui.LostItemViewModel
import com.example.lostfound.ui.LostItemAdapter


@AndroidEntryPoint
class StudentDashboardActivity : AppCompatActivity() {

    private lateinit var binding: ActivityStudentDashboardBinding
    private val lostItemViewModel: LostItemViewModel by viewModels()
    private lateinit var lostItemAdapter: LostItemAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityStudentDashboardBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Get user email from intent (should be passed from login)
        val userEmail = intent.getStringExtra("user_email") ?: "student@strathmore.edu"

        // Setup RecyclerView
        lostItemAdapter = LostItemAdapter { /* handle item click if needed */ }
        binding.recyclerViewLostItems.apply {
            layoutManager = LinearLayoutManager(this@StudentDashboardActivity)
            adapter = lostItemAdapter
        }

        // Observe user's lost items
        lifecycleScope.launchWhenStarted {
            lostItemViewModel.userLostItems.collectLatest { items ->
                lostItemAdapter.submitList(items)
                binding.tvNoItems.visibility = if (items.isEmpty()) android.view.View.VISIBLE else android.view.View.GONE
            }
        }

        // Fetch lost items for this user
        lostItemViewModel.getLostItemsByUser(userEmail)

        setupListeners(userEmail)
    }

    private fun setupListeners(userEmail: String) {
        binding.fabReportLost.setOnClickListener {
            startActivity(Intent(this, ReportLostItemActivity::class.java))
        }

        binding.btnSearchItems.setOnClickListener {
            Toast.makeText(this, "Search feature coming soon", Toast.LENGTH_SHORT).show()
        }

        binding.btnViewProfile.setOnClickListener {
            val intent = Intent(this, ProfileActivity::class.java)
            intent.putExtra("user_email", userEmail)
            startActivity(intent)
        }
    }
}
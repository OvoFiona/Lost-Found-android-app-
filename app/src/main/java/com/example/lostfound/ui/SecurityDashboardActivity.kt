package com.example.lostfound.ui

import android.content.Intent
import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.lostfound.databinding.ActivitySecurityDashboardBinding
import com.example.lostfound.ui.ItemDetailActivity
import com.example.lostfound.ui.ProfileActivity
import com.example.lostfound.ui.FoundItemViewModel
import com.example.lostfound.ui.LostItemViewModel
import com.example.lostfound.ui.UserViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class SecurityDashboardActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySecurityDashboardBinding
    private val lostItemViewModel: LostItemViewModel by viewModels()
    private val foundItemViewModel: FoundItemViewModel by viewModels()
    private val userViewModel: UserViewModel by viewModels()

    private lateinit var lostItemAdapter: LostItemAdapter
    private lateinit var foundItemAdapter: FoundItemAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySecurityDashboardBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecyclerViews()
       // setupObservers()
        setupListeners()
    }

    private fun setupRecyclerViews() {
        lostItemAdapter = LostItemAdapter(
            onItemClick = { item ->
                val intent = Intent(this, ItemDetailActivity::class.java).apply {
                    putExtra("ITEM_ID", item.id)
                    putExtra("ITEM_TYPE", "LOST")
                }
                startActivity(intent)
            }
        )

        foundItemAdapter = FoundItemAdapter(
            onItemClick = { item ->
                val intent = Intent(this, ItemDetailActivity::class.java).apply {
                    putExtra("ITEM_ID", item.id)
                    putExtra("ITEM_TYPE", "FOUND")
                }
                startActivity(intent)
            }
        )

        binding.recyclerViewLostItems.apply {
            layoutManager = LinearLayoutManager(this@SecurityDashboardActivity)
            adapter = lostItemAdapter
        }

        //binding.recyclerViewFoundItems.apply {
        //    layoutManager = LinearLayoutManager(this@SecurityDashboardActivity)
        //    adapter = foundItemAdapter
     //}
    //}

    //private fun setupObservers() {
     //   userViewModel.currentUser.observe(this) { user ->
     //       user?.let {
      //          binding.tvWelcome.text = "Welcome, ${it.name}"
      //          foundItemViewModel.getFoundItemsByUser(it.email)
      //      }
       // }

      //  lostItemViewModel.allLostItems.observe(this) { items ->
       //     lostItemAdapter.submitList(items)
       // }

       // foundItemViewModel.userFoundItems.observe(this) { items ->
       //     foundItemAdapter.submitList(items)
       // }
    }

    private fun setupListeners() {
        binding.fabRecordFound.setOnClickListener {
            startActivity(Intent(this, RecordFoundItemActivity::class.java))
        }

        binding.btnVerifyClaims.setOnClickListener {
            startActivity(Intent(this, VerifyClaimsActivity::class.java))
        }

        binding.btnAllItems.setOnClickListener {
            startActivity(Intent(this, AllItemsActivity::class.java))
        }

        binding.btnViewProfile.setOnClickListener {
            startActivity(Intent(this, ProfileActivity::class.java))
        }
    }
}
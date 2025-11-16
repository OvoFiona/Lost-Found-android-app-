package com.example.lostfound.ui

import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.viewpager2.widget.ViewPager2
import com.example.lostfound.databinding.ActivityAllItemsBinding
import com.example.lostfound.ui.ItemsPagerAdapter
import com.google.android.material.tabs.TabLayoutMediator
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class AllItemsActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAllItemsBinding
    private val lostItemViewModel: LostItemViewModel by viewModels()
    private val foundItemViewModel: FoundItemViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAllItemsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupViewPager()
    }

    private fun setupViewPager() {
        val pagerAdapter = ItemsPagerAdapter(this)
        binding.viewPager.adapter = pagerAdapter

        TabLayoutMediator(binding.tabLayout, binding.viewPager) { tab, position ->
            tab.text = when (position) {
                0 -> "Lost Items"
                1 -> "Found Items"
                else -> "All Items"
            }
        }.attach()
    }
}
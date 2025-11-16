package com.example.lostfound.ui

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter
import com.example.lostfound.ui.LostItemsFragment
import com.example.lostfound.ui.FoundItemsFragment

class ItemsPagerAdapter(fragmentActivity: FragmentActivity) : FragmentStateAdapter(fragmentActivity) {

    override fun getItemCount(): Int = 2

    override fun createFragment(position: Int): Fragment {
        return when (position) {
            0 -> LostItemsFragment()
            1 -> FoundItemsFragment()
            else -> LostItemsFragment()
        }
    }
}
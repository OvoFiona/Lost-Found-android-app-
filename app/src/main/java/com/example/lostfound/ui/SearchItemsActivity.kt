package com.example.lostfound.ui

import android.content.Intent
import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.lostfound.databinding.ActivitySearchItemsBinding
import com.example.lostfound.ui.SearchViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class SearchItemsActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySearchItemsBinding
    private val searchViewModel: SearchViewModel by viewModels()

    private lateinit var lostItemAdapter: LostItemAdapter
    private lateinit var foundItemAdapter: FoundItemAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySearchItemsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecyclerViews()
        //setupObservers()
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

        binding.recyclerViewLostResults.apply {
            layoutManager = LinearLayoutManager(this@SearchItemsActivity)
            adapter = lostItemAdapter
        }

        binding.recyclerViewFoundResults.apply {
            layoutManager = LinearLayoutManager(this@SearchItemsActivity)
            adapter = foundItemAdapter
        }
    }

   // private fun setupObservers() {
   //     searchViewModel.lostItemsResults.observe(this) { items ->
   //         lostItemAdapter.submitList(items)
   //         binding.tvNoLostResults.visibility = if (items.isEmpty()) android.view.View.VISIBLE else android.view.View.GONE
   //     }

   //     searchViewModel.foundItemsResults.observe(this) { items ->
   //         foundItemAdapter.submitList(items)
   //         binding.tvNoFoundResults.visibility = if (items.isEmpty()) android.view.View.VISIBLE else android.view.View.GONE
    //    }

    //    searchViewModel.isSearching.observe(this) { isSearching ->
    //        binding.progressBar.visibility = if (isSearching) android.view.View.VISIBLE else android.view.View.GONE
    //    }
   // }


    private fun setupListeners() {
        binding.btnSearch.setOnClickListener {
            val query = binding.etSearchQuery.text.toString().trim()
            if (query.isNotEmpty()) {
                searchViewModel.searchItems(query)
            }
        }

        binding.etSearchQuery.setOnEditorActionListener { _, _, _ ->
            val query = binding.etSearchQuery.text.toString().trim()
            if (query.isNotEmpty()) {
                searchViewModel.searchItems(query)
            }
            true
        }

        binding.btnClear.setOnClickListener {
            binding.etSearchQuery.text.clear()
            searchViewModel.clearSearch()
        }
    }
}
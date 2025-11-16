package com.example.lostfound.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.lostfound.databinding.FragmentFoundItemsBinding
import com.example.lostfound.ui.FoundItemAdapter
import com.example.lostfound.ui.FoundItemViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class FoundItemsFragment : Fragment() {

    private var _binding: FragmentFoundItemsBinding? = null
    private val binding get() = _binding!!

    //private val foundItemViewModel: FoundItemViewModel by viewModels()

    private lateinit var foundItemAdapter: FoundItemAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentFoundItemsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerView()
        //setupObservers()
    }

    private fun setupRecyclerView() {
        foundItemAdapter = FoundItemAdapter(
            onItemClick = { item ->
                // Handle item click
            }
        )

        binding.recyclerViewFoundItems.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = foundItemAdapter
        }
    }

    //private fun setupObservers() {
    //    foundItemViewModel.allFoundItems.observe(viewLifecycleOwner) { items ->
    //        foundItemAdapter.submitList(items)
    //        binding.tvNoItems.visibility = if (items.isEmpty()) View.VISIBLE else View.GONE
    //    }
   // }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
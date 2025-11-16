package com.example.lostfound.ui

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.lostfound.databinding.FragmentLostItemsBinding
import com.example.lostfound.ui.LostItemAdapter
import com.example.lostfound.ui.LostItemViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class LostItemsFragment : Fragment() {

    private var _binding: FragmentLostItemsBinding? = null
    private val binding get() = _binding!!

    //private val lostItemViewModel: LostItemViewModel by viewModels

    private lateinit var lostItemAdapter: LostItemAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentLostItemsBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerView()
       // setupObservers()
    }

    private fun setupRecyclerView() {
        lostItemAdapter = LostItemAdapter(
            onItemClick = { item ->
                // Handle item click
            }
        )

        binding.recyclerViewLostItems.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = lostItemAdapter
        }
    }

   // private fun setupObservers() {
    //    lostItemViewModel.allLostItems.observe(viewLifecycleOwner) { items ->
    //        lostItemAdapter.submitList(items)
   //         binding.tvNoItems.visibility = if (items.isEmpty()) View.VISIBLE else View.GONE
   //     }
  //  }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
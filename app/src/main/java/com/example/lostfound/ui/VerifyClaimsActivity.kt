package com.example.lostfound.ui

import android.os.Bundle
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.lostfound.database.FoundItem
import com.example.lostfound.databinding.ActivityVerifyClaimsBinding
import com.example.lostfound.ui.FoundItemViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class VerifyClaimsActivity : AppCompatActivity() {

    private lateinit var binding: ActivityVerifyClaimsBinding
    private val foundItemViewModel: FoundItemViewModel by viewModels()

    private lateinit var foundItemAdapter: FoundItemAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityVerifyClaimsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRecyclerView()
       // setupObservers()
    }

    private fun setupRecyclerView() {
        foundItemAdapter = FoundItemAdapter(
            onItemClick = { item ->
                // Show claim verification dialog
                showClaimVerificationDialog(item)
            }
        )

        binding.recyclerViewClaims.apply {
            layoutManager = LinearLayoutManager(this@VerifyClaimsActivity)
            adapter = foundItemAdapter
        }
    }

    //private fun setupObservers() {
      //  foundItemViewModel.getFoundItemsByClaimStatus(false).observe(this) { items ->
        //    foundItemAdapter.submitList(items)
          //  binding.tvNoClaims.visibility = if (items.isEmpty()) android.view.View.VISIBLE else android.view.View.GONE
        //}

        //foundItemViewModel.operationStatus.observe(this) { status ->
          //  when (status) {
            //    is OperationStatus.Success -> {
              //      Toast.makeText(this, status.message, Toast.LENGTH_SHORT).show()
                //}
                //is OperationStatus.Error -> {
                  //  Toast.makeText(this, status.message, Toast.LENGTH_SHORT).show()
              //  }
                //else -> {}
            //}
        //}
    //}

    private fun showClaimVerificationDialog(item: FoundItem) {
        // Implement claim verification dialog
        // This would show claim details and allow security to verify/approve claims
        Toast.makeText(this, "Verify claim for: ${item.itemName}", Toast.LENGTH_SHORT).show()
    }
}
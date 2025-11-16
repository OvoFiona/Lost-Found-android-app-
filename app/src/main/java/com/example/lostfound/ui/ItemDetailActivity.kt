package com.example.lostfound.ui

import android.os.Bundle
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.lostfound.databinding.ActivityItemDetailBinding
import com.example.lostfound.ui.FoundItemViewModel
import com.example.lostfound.ui.LostItemViewModel
import com.example.lostfound.ui.UserViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class ItemDetailActivity : AppCompatActivity() {

    private lateinit var binding: ActivityItemDetailBinding
    private val lostItemViewModel: LostItemViewModel by viewModels()
    private val foundItemViewModel: FoundItemViewModel by viewModels()
    private val userViewModel: UserViewModel by viewModels()

    private var itemId: Long = -1
    private var itemType: String = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityItemDetailBinding.inflate(layoutInflater)
        setContentView(binding.root)

        itemId = intent.getLongExtra("ITEM_ID", -1)
        itemType = intent.getStringExtra("ITEM_TYPE") ?: ""

        if (itemId == -1L || itemType.isEmpty()) {
            Toast.makeText(this, "Invalid item", Toast.LENGTH_SHORT).show()
            finish()
            return
        }

       // setupObservers()
        loadItemDetails()
    }

    //private fun setupObservers() {
        //lostItemViewModel.operationStatus.observe(this) { status ->
         //   when (status) {
         //       is OperationStatus.Success -> {
         //           Toast.makeText(this, status.message, Toast.LENGTH_SHORT).show()
         //           finish()
         //       }
         //       is OperationStatus.Error -> {
         //           Toast.makeText(this, status.message, Toast.LENGTH_SHORT).show()
         //       }
          //      else -> {}
         //   }
       // }

       // foundItemViewModel.operationStatus.observe(this) { status ->
        //    when (status) {
        //        is OperationStatus.Success -> {
        //            Toast.makeText(this, status.message, Toast.LENGTH_SHORT).show()
        //            finish()
        //        }
        //        is OperationStatus.Error -> {
        //            Toast.makeText(this, status.message, Toast.LENGTH_SHORT).show()
        //        }
         //       else -> {}
         //   }
      //  }
   // }

    private fun loadItemDetails() {
        when (itemType) {
            "LOST" -> {
                loadLostItemDetails()
            }
            "FOUND" -> {
                loadFoundItemDetails()
            }
        }
    }

    private fun loadLostItemDetails() {
        // Implement lost item details loading
    }

    private fun loadFoundItemDetails() {
        // Implement found item details loading
    }
}
package com.example.lostfound.ui

import android.app.DatePickerDialog
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.lostfound.databinding.ActivityRecordFoundItemBinding
import com.example.lostfound.database.FoundItem
import com.example.lostfound.ui.FoundItemViewModel
import com.example.lostfound.ui.UserViewModel
import dagger.hilt.android.AndroidEntryPoint
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

@AndroidEntryPoint
class RecordFoundItemActivity : AppCompatActivity() {

    private lateinit var binding: ActivityRecordFoundItemBinding
    private val foundItemViewModel: FoundItemViewModel by viewModels()
    private val userViewModel: UserViewModel by viewModels()

    private val calendar = Calendar.getInstance()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRecordFoundItemBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupCategorySpinner()
        setupDatePicker()
        //setupObservers()
        setupListeners()
    }

    private fun setupCategorySpinner() {
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, FoundItem.CATEGORIES)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spinnerCategory.adapter = adapter
    }

    private fun setupDatePicker() {
        binding.etDateFound.setOnClickListener {
            val datePicker = DatePickerDialog(
                this,
                { _, year, month, day ->
                    calendar.set(year, month, day)
                    updateDateText()
                },
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH)
            )
            datePicker.show()
        }
    }

    private fun updateDateText() {
        val dateFormat = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
        binding.etDateFound.setText(dateFormat.format(calendar.time))
    }

    //private fun setupObservers() {
     //   foundItemViewModel.operationStatus.observe(this) { status ->
     //       when (status) {
    //            is OperationStatus.Success -> {
     //               Toast.makeText(this, status.message, Toast.LENGTH_SHORT).show()
     //               finish()
     //           }
     //           is OperationStatus.Error -> {
    //                Toast.makeText(this, status.message, Toast.LENGTH_SHORT).show()
    //            }
    //            else -> {}
     //       }
     //   }
   // }

    private fun setupListeners() {
        binding.btnSubmit.setOnClickListener {
            submitFoundItem()
        }

        binding.btnCancel.setOnClickListener {
            finish()
        }
    }

    private fun submitFoundItem() {
        val currentUser = userViewModel.currentUser.value ?: return

        val itemName = binding.etItemName.text.toString().trim()
        val description = binding.etDescription.text.toString().trim()
        val locationFound = binding.etLocationFound.text.toString().trim()
        val dateFound = binding.etDateFound.text.toString().trim()
        val category = binding.spinnerCategory.selectedItem.toString()
        val storageLocation = binding.etStorageLocation.text.toString().trim()

        if (validateInputs(itemName, description, locationFound, dateFound, storageLocation)) {
            val foundItem = FoundItem(
                itemName = itemName,
                description = description,
                locationFound = locationFound,
                dateFound = dateFound,
                foundByEmail = currentUser.email,
                foundByName = currentUser.name,
                category = category,
                storageLocation = storageLocation
            )

            foundItemViewModel.recordFoundItem(foundItem)
        }
    }

    private fun validateInputs(
        itemName: String,
        description: String,
        locationFound: String,
        dateFound: String,
        storageLocation: String
    ): Boolean {
        if (itemName.isEmpty()) {
            binding.etItemName.error = "Item name is required"
            return false
        }

        if (description.isEmpty()) {
            binding.etDescription.error = "Description is required"
            return false
        }

        if (locationFound.isEmpty()) {
            binding.etLocationFound.error = "Location found is required"
            return false
        }

        if (dateFound.isEmpty()) {
            binding.etDateFound.error = "Date found is required"
            return false
        }

        if (storageLocation.isEmpty()) {
            binding.etStorageLocation.error = "Storage location is required"
            return false
        }

        return true
    }
}
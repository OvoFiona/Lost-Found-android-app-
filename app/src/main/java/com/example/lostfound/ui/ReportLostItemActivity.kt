package com.example.lostfound.ui

import android.app.DatePickerDialog
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.lostfound.databinding.ActivityReportLostItemBinding
import com.example.lostfound.database.LostItem
import com.example.lostfound.ui.LostItemViewModel
import com.example.lostfound.ui.UserViewModel
import dagger.hilt.android.AndroidEntryPoint
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

@AndroidEntryPoint
class ReportLostItemActivity : AppCompatActivity() {

    private lateinit var binding: ActivityReportLostItemBinding
    private val lostItemViewModel: LostItemViewModel by viewModels()
    private val userViewModel: UserViewModel by viewModels()

    private val calendar = Calendar.getInstance()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityReportLostItemBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupCategorySpinner()
        setupDatePicker()
        //setupObservers()
        setupListeners()
    }

    private fun setupCategorySpinner() {
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, LostItem.CATEGORIES)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spinnerCategory.adapter = adapter
    }

    private fun setupDatePicker() {
        binding.DateLost.setOnClickListener {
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
        binding.DateLost.setText(dateFormat.format(calendar.time))
    }

    //private fun setupObservers() {
     //   lostItemViewModel.operationStatus.observe(this) { status ->
     //       when (status) {
     //           is OperationStatus.Success -> {
     //               Toast.makeText(this, status.message, Toast.LENGTH_SHORT).show()
     //               finish()
     //           }
     //           is OperationStatus.Error -> {
     //               Toast.makeText(this, status.message, Toast.LENGTH_SHORT).show()
     //           }
    //            else -> {}
    //        }
    //    }
    //}

    private fun setupListeners() {
        binding.btnSubmit.setOnClickListener {
            submitLostItem()
        }

        binding.btnCancel.setOnClickListener {
            finish()
        }
    }

    private fun submitLostItem() {
        val currentUser = userViewModel.currentUser.value ?: return

        val itemName = binding.etItemName.text.toString().trim()
        val description = binding.etDescription.text.toString().trim()
        val location = binding.etLocation.text.toString().trim()
        val dateLost = binding.DateLost.text.toString().trim()
        val category = binding.spinnerCategory.selectedItem.toString()

        if (validateInputs(itemName, description, location, dateLost)) {
            val lostItem = LostItem(
                itemName = itemName,
                description = description,
                location = location,
                dateLost = dateLost,
                reporterEmail = currentUser.email,
                reporterName = currentUser.name,
                category = category
            )

            lostItemViewModel.reportLostItem(lostItem)
        }
    }

    private fun validateInputs(
        itemName: String,
        description: String,
        location: String,
        dateLost: String
    ): Boolean {
        if (itemName.isEmpty()) {
            binding.etItemName.error = "Item name is required"
            return false
        }

        if (description.isEmpty()) {
            binding.etDescription.error = "Description is required"
            return false
        }

        if (location.isEmpty()) {
            binding.etLocation.error = "Location is required"
            return false
        }

        if (dateLost.isEmpty()) {
            binding.DateLost.error = "Date lost is required"
            return false
        }

        return true
    }
}
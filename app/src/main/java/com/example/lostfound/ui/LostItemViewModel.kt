package com.example.lostfound.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.lostfound.database.LostItem
import com.example.lostfound.ui.LostItemRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LostItemViewModel @Inject constructor(
    private val lostItemRepository: LostItemRepository
) : ViewModel() {

    val allLostItems = lostItemRepository.getAllLostItems()

    private val _userLostItems = MutableStateFlow<List<LostItem>>(emptyList())
    val userLostItems: StateFlow<List<LostItem>> = _userLostItems

    private val _searchResults = MutableStateFlow<List<LostItem>>(emptyList())
    val searchResults: StateFlow<List<LostItem>> = _searchResults

    private val _operationStatus = MutableStateFlow<OperationStatus>(OperationStatus.Idle)
    val operationStatus: StateFlow<OperationStatus> = _operationStatus

    fun reportLostItem(item: LostItem) {
        viewModelScope.launch {
            try {
                lostItemRepository.reportLostItem(item)
                _operationStatus.value = OperationStatus.Success("Item reported successfully!")
            } catch (e: Exception) {
                _operationStatus.value = OperationStatus.Error("Failed to report item: ${e.message}")
            }
        }
    }

    fun getLostItemsByUser(email: String) {
        viewModelScope.launch {
            lostItemRepository.getLostItemsByUser(email).collect { items ->
                _userLostItems.value = items
            }
        }
    }

    fun searchLostItems(query: String) {
        viewModelScope.launch {
            lostItemRepository.searchLostItems(query).collect { items ->
                _searchResults.value = items
            }
        }
    }

    fun markItemAsFound(itemId: Long) {
        viewModelScope.launch {
            try {
                lostItemRepository.markItemAsFound(itemId)
                _operationStatus.value = OperationStatus.Success("Item marked as found!")
            } catch (e: Exception) {
                _operationStatus.value = OperationStatus.Error("Failed to update item: ${e.message}")
            }
        }
    }

    fun resetOperationStatus() {
        _operationStatus.value = OperationStatus.Idle
    }
}
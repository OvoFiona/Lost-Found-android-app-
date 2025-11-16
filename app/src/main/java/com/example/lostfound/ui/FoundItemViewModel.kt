package com.example.lostfound.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.lostfound.database.FoundItem
import com.example.lostfound.ui.FoundItemRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class FoundItemViewModel @Inject constructor(
    private val foundItemRepository: FoundItemRepository
) : ViewModel() {

    val allFoundItems = foundItemRepository.getAllFoundItems()

    private val _userFoundItems = MutableStateFlow<List<FoundItem>>(emptyList())
    val userFoundItems: StateFlow<List<FoundItem>> = _userFoundItems

    private val _searchResults = MutableStateFlow<List<FoundItem>>(emptyList())
    val searchResults: StateFlow<List<FoundItem>> = _searchResults

    private val _operationStatus = MutableStateFlow<OperationStatus>(OperationStatus.Idle)
    val operationStatus: StateFlow<OperationStatus> = _operationStatus

    fun recordFoundItem(item: FoundItem) {
        viewModelScope.launch {
            try {
                foundItemRepository.recordFoundItem(item)
                _operationStatus.value = OperationStatus.Success("Item recorded successfully!")
            } catch (e: Exception) {
                _operationStatus.value = OperationStatus.Error("Failed to record item: ${e.message}")
            }
        }
    }

    fun getFoundItemsByUser(email: String) {
        viewModelScope.launch {
            foundItemRepository.getFoundItemsByUser(email).collect { items ->
                _userFoundItems.value = items
            }
        }
    }

    fun searchFoundItems(query: String) {
        viewModelScope.launch {
            foundItemRepository.searchFoundItems(query).collect { items ->
                _searchResults.value = items
            }
        }
    }

    fun markItemAsClaimed(itemId: Long, claimedBy: String) {
        viewModelScope.launch {
            try {
                foundItemRepository.markItemAsClaimed(itemId, claimedBy)
                _operationStatus.value = OperationStatus.Success("Item marked as claimed!")
            } catch (e: Exception) {
                _operationStatus.value = OperationStatus.Error("Failed to update item: ${e.message}")
            }
        }
    }

    fun resetOperationStatus() {
        _operationStatus.value = OperationStatus.Idle
    }
}
package com.example.lostfound.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.lostfound.database.FoundItem
import com.example.lostfound.database.LostItem
import com.example.lostfound.ui.FoundItemRepository
import com.example.lostfound.ui.LostItemRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class SearchViewModel @Inject constructor(
    private val lostItemRepository: LostItemRepository,
    private val foundItemRepository: FoundItemRepository
) : ViewModel() {

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery

    private val _lostItemsResults = MutableStateFlow<List<LostItem>>(emptyList())
    val lostItemsResults: StateFlow<List<LostItem>> = _lostItemsResults

    private val _foundItemsResults = MutableStateFlow<List<FoundItem>>(emptyList())
    val foundItemsResults: StateFlow<List<FoundItem>> = _foundItemsResults

    private val _isSearching = MutableStateFlow(false)
    val isSearching: StateFlow<Boolean> = _isSearching

    fun setSearchQuery(query: String) {
        _searchQuery.value = query
    }

    fun searchItems(query: String) {
        _isSearching.value = true
        viewModelScope.launch {
            lostItemRepository.searchLostItems(query).collect { lostItems ->
                _lostItemsResults.value = lostItems
            }

            foundItemRepository.searchFoundItems(query).collect { foundItems ->
                _foundItemsResults.value = foundItems
            }
            _isSearching.value = false
        }
    }

    fun clearSearch() {
        _searchQuery.value = ""
        _lostItemsResults.value = emptyList()
        _foundItemsResults.value = emptyList()
    }
}
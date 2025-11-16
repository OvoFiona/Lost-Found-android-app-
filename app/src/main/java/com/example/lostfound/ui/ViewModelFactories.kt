package com.example.lostfound.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.lostfound.ui.FoundItemRepository
import com.example.lostfound.ui.LostItemRepository
import com.example.lostfound.ui.UserRepository

@Suppress("UNCHECKED_CAST")
class AuthViewModelFactory(
    private val userRepository: UserRepository
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(AuthViewModel::class.java)) {
            return AuthViewModel(userRepository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}

class LostItemViewModelFactory(
    private val lostItemRepository: LostItemRepository
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(LostItemViewModel::class.java)) {
            return LostItemViewModel(lostItemRepository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}

class FoundItemViewModelFactory(
    private val foundItemRepository: FoundItemRepository
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(FoundItemViewModel::class.java)) {
            return FoundItemViewModel(foundItemRepository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}

class SearchViewModelFactory(
    private val lostItemRepository: LostItemRepository,
    private val foundItemRepository: FoundItemRepository
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(SearchViewModel::class.java)) {
            return SearchViewModel(lostItemRepository, foundItemRepository) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
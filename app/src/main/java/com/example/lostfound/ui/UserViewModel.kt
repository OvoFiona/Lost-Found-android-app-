package com.example.lostfound.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.lostfound.database.User
import com.example.lostfound.ui.UserRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class UserViewModel @Inject constructor(
    private val userRepository: UserRepository
) : ViewModel() {

    private val _currentUser = MutableStateFlow<User?>(null)
    val currentUser: StateFlow<User?> = _currentUser

    private val _operationStatus = MutableStateFlow<OperationStatus>(OperationStatus.Idle)
    val operationStatus: StateFlow<OperationStatus> = _operationStatus

    fun setCurrentUser(user: User) {
        _currentUser.value = user
    }

    fun updateUserProfile(user: User) {
        viewModelScope.launch {
            try {
                userRepository.updateUser(user)
                _currentUser.value = user
                _operationStatus.value = OperationStatus.Success("Profile updated successfully")
            } catch (e: Exception) {
                _operationStatus.value = OperationStatus.Error("Failed to update profile: ${e.message}")
            }
        }
    }

    fun getUserByEmail(email: String) {
        viewModelScope.launch {
            try {
                val user = userRepository.getUserByEmail(email)
                _currentUser.value = user
            } catch (e: Exception) {
                _operationStatus.value = OperationStatus.Error("Failed to get user: ${e.message}")
            }
        }
    }

    fun resetOperationStatus() {
        _operationStatus.value = OperationStatus.Idle
    }
}

sealed class OperationStatus {
    object Idle : OperationStatus()
    data class Success(val message: String) : OperationStatus()
    data class Error(val message: String) : OperationStatus()
}
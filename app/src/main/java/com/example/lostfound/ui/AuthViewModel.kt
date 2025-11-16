package com.example.lostfound.ui


import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.lostfound.database.AuthResult
import com.example.lostfound.database.User
import com.example.lostfound.ui.UserRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class AuthViewModel @Inject constructor(
    private val userRepository: UserRepository
) : ViewModel() {

    private val _authState = MutableStateFlow<AuthResult>(AuthResult.Loading)
    val authState: StateFlow<AuthResult> = _authState

    fun registerUser(user: User) {
        viewModelScope.launch {
            _authState.value = AuthResult.Loading
            try {
                val success = userRepository.registerUser(user)
                if (success) {
                    _authState.value = AuthResult.Success(user)
                } else {
                    _authState.value = AuthResult.Error("Email already exists")
                }
            } catch (e: Exception) {
                _authState.value = AuthResult.Error("Registration failed: ${e.message}")
            }
        }
    }

    fun loginUser(email: String, password: String) {
        viewModelScope.launch {
            _authState.value = AuthResult.Loading
            try {
                val user = userRepository.loginUser(email, password)
                if (user != null) {
                    _authState.value = AuthResult.Success(user)
                } else {
                    _authState.value = AuthResult.Error("Invalid email or password")
                }
            } catch (e: Exception) {
                _authState.value = AuthResult.Error("Login failed: ${e.message}")
            }
        }
    }

    fun resetAuthState() {
        _authState.value = AuthResult.Loading
    }
}
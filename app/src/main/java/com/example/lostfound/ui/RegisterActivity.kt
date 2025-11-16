package com.example.lostfound.ui

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.lostfound.databinding.ActivityRegisterBinding
import com.example.lostfound.database.AuthResult
import com.example.lostfound.database.User
import com.example.lostfound.ui.LoginActivity
import com.example.lostfound.ui.AuthViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class RegisterActivity : AppCompatActivity() {

    private lateinit var binding: ActivityRegisterBinding
    private val authViewModel: AuthViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRegisterBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupRoleSpinner()
        //setupObservers()
        setupListeners()
    }

    private fun setupRoleSpinner() {
        val roles = arrayOf("Student", "Security Guard")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, roles)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spinnerRole.adapter = adapter
    }

    //private fun setupObservers() {
    //    authViewModel.authState.observe(this) { result ->
    //        when (result) {
    //            is AuthResult.Success -> {
    //                Toast.makeText(this, "Registration successful!", Toast.LENGTH_SHORT).show()
    //                startActivity(Intent(this, LoginActivity::class.java))
    //                finish()
    //            }
    //            is AuthResult.Error -> {
     //               Toast.makeText(this, result.message, Toast.LENGTH_SHORT).show()
     //           }
     //           AuthResult.Loading -> {
                    // Show loading indicator
    //            }
    //        }
     //   }
    //}

    private fun setupListeners() {
        binding.btnRegister.setOnClickListener {
            val name = binding.etName.text.toString().trim()
            val email = binding.etEmail.text.toString().trim()
            val password = binding.etPassword.text.toString().trim()
            val confirmPassword = binding.etConfirmPassword.text.toString().trim()
            val phone = binding.etPhone.text.toString().trim()
            val studentId = binding.etStudentId.text.toString().trim()
            val selectedRole = binding.spinnerRole.selectedItem.toString()

            if (validateInputs(name, email, password, confirmPassword, phone, studentId, selectedRole)) {
                val role = if (selectedRole == "Student") User.ROLE_STUDENT else User.ROLE_SECURITY_GUARD

                val user = User(
                    email = email,
                    name = name,
                    password = password,
                    role = role,
                    phoneNumber = phone,
                    studentId = if (role == User.ROLE_STUDENT) studentId else null
                )

                authViewModel.registerUser(user)
            }
        }

        binding.tvLogin.setOnClickListener {
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
        }
    }

    private fun validateInputs(
        name: String,
        email: String,
        password: String,
        confirmPassword: String,
        phone: String,
        studentId: String,
        role: String
    ): Boolean {
        if (name.isEmpty()) {
            binding.etName.error = "Name is required"
            return false
        }

        if (email.isEmpty()) {
            binding.etEmail.error = "Email is required"
            return false
        }

        if (!email.endsWith("@strathmore.edu")) {
            binding.etEmail.error = "Please use your Strathmore email"
            return false
        }

        if (password.isEmpty()) {
            binding.etPassword.error = "Password is required"
            return false
        }

        if (password.length < 6) {
            binding.etPassword.error = "Password must be at least 6 characters"
            return false
        }

        if (password != confirmPassword) {
            binding.etConfirmPassword.error = "Passwords do not match"
            return false
        }

        if (phone.isEmpty()) {
            binding.etPhone.error = "Phone number is required"
            return false
        }

        if (role == "Student" && studentId.isEmpty()) {
            binding.etStudentId.error = "Student ID is required"
            return false
        }

        return true
    }
}
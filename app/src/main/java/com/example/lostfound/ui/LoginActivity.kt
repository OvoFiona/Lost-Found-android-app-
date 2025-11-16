package com.example.lostfound.ui

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.lostfound.R
import com.example.lostfound.databinding.ActivityLoginBinding
import com.example.lostfound.database.User
import com.example.lostfound.ui.StudentDashboardActivity
import com.example.lostfound.ui.SecurityDashboardActivity
import com.example.lostfound.ui.AuthViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding
    private val authViewModel: AuthViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupListeners()

        // For testing - create a test user
        createTestUser()
    }

    private fun setupListeners() {
        binding.btnLogin.setOnClickListener {
            val email = binding.etEmail.text.toString().trim()
            val password = binding.etPassword.text.toString().trim()
            val userType = when (binding.radioUserType.checkedRadioButtonId) {
                R.id.radioStudent -> "student"
                R.id.radioSecurity -> "security"
                else -> "student"
            }

            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (email.endsWith("@strathmore.edu")) {
                if (userType == "security") {
                    startActivity(Intent(this, SecurityDashboardActivity::class.java))
                } else {
                    startActivity(Intent(this, StudentDashboardActivity::class.java))
                }
                finish()
            } else {
                Toast.makeText(this, "Please use Strathmore email", Toast.LENGTH_SHORT).show()
            }
        }

        binding.tvRegister.setOnClickListener {
            Toast.makeText(this, "Register feature coming soon", Toast.LENGTH_SHORT).show()
        }
    }

    private fun createTestUser() {
        // This is just for testing - in real app, users would register first
        val testUser = User(
            email = "test@strathmore.edu",
            name = "Test User",
            password = "password",
            role = User.ROLE_STUDENT,
            phoneNumber = "0712345678",
            studentId = "123456"
        )

        // Pre-fill for testing
        binding.etEmail.setText("student@strathmore.edu")
        binding.etPassword.setText("password")
    }
}
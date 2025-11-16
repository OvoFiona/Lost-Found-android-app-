package com.example.lostfound.ui

import android.content.Intent
import android.os.Bundle

import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import com.example.lostfound.R
import com.example.lostfound.ui.LoginActivity
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject
import kotlinx.coroutines.launch
import com.example.lostfound.ui.UserRepository
import com.example.lostfound.database.User


@AndroidEntryPoint
class ProfileActivity : AppCompatActivity() {

    private lateinit var etName: EditText
    private lateinit var etEmail: EditText
    private lateinit var etPhone: EditText
    private lateinit var etStudentId: EditText
    private lateinit var tvRole: TextView
    private lateinit var tvStudentIdLabel: TextView
    private lateinit var btnUpdateProfile: Button
    private lateinit var btnLogout: Button


    @Inject lateinit var userRepository: UserRepository
    private var currentUser: User? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        // Initialize views
        etName = findViewById(R.id.etName)
        etEmail = findViewById(R.id.etEmail)
        etPhone = findViewById(R.id.etPhone)
        etStudentId = findViewById(R.id.etStudentId)
        tvRole = findViewById(R.id.tvRole)
        tvStudentIdLabel = findViewById(R.id.tvStudentIdLabel)
        btnUpdateProfile = findViewById(R.id.btnUpdateProfile)
        btnLogout = findViewById(R.id.btnLogout)

        val userEmail = intent.getStringExtra("user_email")
        if (userEmail != null) {
            fetchAndDisplayUser(userEmail)
        } else {
            Toast.makeText(this, "No user email provided", Toast.LENGTH_SHORT).show()
            finish()
        }

        btnUpdateProfile.setOnClickListener {
            updateProfile()
        }

        btnLogout.setOnClickListener {
            logout()
        }
    }

    private fun fetchAndDisplayUser(email: String) {
        lifecycleScope.launch {
            val user = userRepository.getUserByEmail(email)
            if (user != null) {
                currentUser = user
                etName.setText(user.name)
                etEmail.setText(user.email)
                etPhone.setText(user.phoneNumber ?: "")
                etStudentId.setText(user.studentId ?: "")
                tvRole.text = if (user.isStudent()) "Student" else "Security Guard"
                tvStudentIdLabel.text = if (user.isStudent()) "Student ID" else ""
                etStudentId.visibility = if (user.isStudent()) android.view.View.VISIBLE else android.view.View.GONE
                tvStudentIdLabel.visibility = if (user.isStudent()) android.view.View.VISIBLE else android.view.View.GONE
            } else {
                Toast.makeText(this@ProfileActivity, "User not found", Toast.LENGTH_SHORT).show()
                finish()
            }
        }
    }



    private fun updateProfile() {
        val name = etName.text.toString()
        val phone = etPhone.text.toString()
        val studentId = etStudentId.text.toString()
        val user = currentUser

        if (user == null) {
            Toast.makeText(this, "No user loaded", Toast.LENGTH_SHORT).show()
            return
        }

        if (name.isEmpty() || phone.isEmpty() || (user.isStudent() && studentId.isEmpty())) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show()
            return
        }

        val updatedUser = user.copy(
            name = name,
            phoneNumber = phone,
            studentId = if (user.isStudent()) studentId else null
        )

        lifecycleScope.launch {
            userRepository.updateUser(updatedUser)
            Toast.makeText(this@ProfileActivity, "Profile updated successfully!", Toast.LENGTH_SHORT).show()
        }
    }

    private fun logout() {
        startActivity(Intent(this, LoginActivity::class.java))
        finish()
    }
}
package com.example.lostfound.database

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "users")
data class User(
    @PrimaryKey
    val email: String,
    val name: String,
    val password: String,
    val role: String, // "STUDENT" or "SECURITY_GUARD"
    val phoneNumber: String? = null,
    val studentId: String? = null,
    val dateCreated: Long = System.currentTimeMillis()
) {
    companion object {
        const val ROLE_STUDENT = "STUDENT"
        const val ROLE_SECURITY_GUARD = "SECURITY_GUARD"
    }

    fun isStudent(): Boolean = role == ROLE_STUDENT
    fun isSecurityGuard(): Boolean = role == ROLE_SECURITY_GUARD
}
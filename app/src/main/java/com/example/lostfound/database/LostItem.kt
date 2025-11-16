package com.example.lostfound.database

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "lost_items")
data class LostItem(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val itemName: String,
    val description: String,
    val location: String,
    val dateLost: String,
    val reporterEmail: String,
    val reporterName: String,
    val isFound: Boolean = false,
    val dateReported: Long = System.currentTimeMillis(),
    val category: String,
    val itemImage: String? = null
) {
    companion object {
        val CATEGORIES = listOf(
            "Electronics", "Documents", "Clothing", "Accessories",
            "Books", "Bags", "Keys", "Other"
        )
    }
}
package com.example.lostfound.database

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "found_items")
data class FoundItem(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val itemName: String,
    val description: String,
    val locationFound: String,
    val dateFound: String,
    val foundByEmail: String,
    val foundByName: String,
    val isClaimed: Boolean = false,
    val claimedBy: String? = null,
    val dateRecorded: Long = System.currentTimeMillis(),
    val category: String,
    val itemImage: String? = null,
    val storageLocation: String? = null
) {
    companion object {
        val CATEGORIES = listOf(
            "Electronics", "Documents", "Clothing", "Accessories",
            "Books", "Bags", "Keys", "Other"
        )
    }
}

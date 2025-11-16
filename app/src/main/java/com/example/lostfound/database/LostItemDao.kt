package com.example.lostfound.database

import androidx.lifecycle.LiveData
import androidx.room.*
import com.example.lostfound.database.LostItem
import kotlinx.coroutines.flow.Flow

@Dao
interface LostItemDao {

    @Insert
    suspend fun insertLostItem(item: LostItem): Long

    @Update
    suspend fun updateLostItem(item: LostItem)

    @Delete
    suspend fun deleteLostItem(item: LostItem)

    @Query("SELECT * FROM lost_items ORDER BY dateReported DESC")
    fun getAllLostItems(): Flow<List<LostItem>>

    @Query("SELECT * FROM lost_items WHERE id = :itemId")
    suspend fun getLostItemById(itemId: Long): LostItem?

    @Query("SELECT * FROM lost_items WHERE reporterEmail = :email ORDER BY dateReported DESC")
    fun getLostItemsByUser(email: String): Flow<List<LostItem>>

    @Query("SELECT * FROM lost_items WHERE itemName LIKE '%' || :query || '%' OR description LIKE '%' || :query || '%' OR location LIKE '%' || :query || '%'")
    fun searchLostItems(query: String): Flow<List<LostItem>>

    @Query("SELECT * FROM lost_items WHERE category = :category")
    fun getLostItemsByCategory(category: String): Flow<List<LostItem>>

    @Query("SELECT * FROM lost_items WHERE isFound = :isFound")
    fun getLostItemsByStatus(isFound: Boolean): Flow<List<LostItem>>

    @Query("UPDATE lost_items SET isFound = :isFound WHERE id = :itemId")
    suspend fun updateLostItemStatus(itemId: Long, isFound: Boolean)
}
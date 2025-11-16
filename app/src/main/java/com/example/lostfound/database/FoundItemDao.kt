package com.example.lostfound.database

import androidx.lifecycle.LiveData
import androidx.room.*
import com.example.lostfound.database.FoundItem
import kotlinx.coroutines.flow.Flow

@Dao
interface FoundItemDao {

    @Insert
    suspend fun insertFoundItem(item: FoundItem): Long

    @Update
    suspend fun updateFoundItem(item: FoundItem)

    @Delete
    suspend fun deleteFoundItem(item: FoundItem)

    @Query("SELECT * FROM found_items ORDER BY dateFound DESC")
    fun getAllFoundItems(): Flow<List<FoundItem>>

    @Query("SELECT * FROM found_items WHERE id = :itemId")
    suspend fun getFoundItemById(itemId: Long): FoundItem?

    @Query("SELECT * FROM found_items WHERE foundByEmail = :email ORDER BY dateFound DESC")
    fun getFoundItemsByUser(email: String): Flow<List<FoundItem>>

    @Query("SELECT * FROM found_items WHERE itemName LIKE '%' || :query || '%' OR description LIKE '%' || :query || '%' OR locationFound LIKE '%' || :query || '%'")
    fun searchFoundItems(query: String): Flow<List<FoundItem>>

    @Query("SELECT * FROM found_items WHERE category = :category")
    fun getFoundItemsByCategory(category: String): Flow<List<FoundItem>>

    @Query("SELECT * FROM found_items WHERE isClaimed = :isClaimed")
    fun getFoundItemsByClaimStatus(isClaimed: Boolean): Flow<List<FoundItem>>

    @Query("UPDATE found_items SET isClaimed = :isClaimed, claimedBy = :claimedBy WHERE id = :itemId")
    suspend fun updateFoundItemClaimStatus(itemId: Long, isClaimed: Boolean, claimedBy: String? = null)
}
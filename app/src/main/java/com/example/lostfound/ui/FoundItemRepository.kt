package com.example.lostfound.ui

import com.example.lostfound.database.FoundItemDao
import com.example.lostfound.database.FoundItem
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class FoundItemRepository @Inject constructor(
    private val foundItemDao: FoundItemDao
) {

    suspend fun recordFoundItem(item: FoundItem): Long {
        return foundItemDao.insertFoundItem(item)
    }

    suspend fun updateFoundItem(item: FoundItem) {
        foundItemDao.updateFoundItem(item)
    }

    suspend fun deleteFoundItem(item: FoundItem) {
        foundItemDao.deleteFoundItem(item)
    }

    fun getAllFoundItems(): Flow<List<FoundItem>> {
        return foundItemDao.getAllFoundItems()
    }

    suspend fun getFoundItemById(itemId: Long): FoundItem? {
        return foundItemDao.getFoundItemById(itemId)
    }

    fun getFoundItemsByUser(email: String): Flow<List<FoundItem>> {
        return foundItemDao.getFoundItemsByUser(email)
    }

    fun searchFoundItems(query: String): Flow<List<FoundItem>> {
        return foundItemDao.searchFoundItems(query)
    }

    fun getFoundItemsByCategory(category: String): Flow<List<FoundItem>> {
        return foundItemDao.getFoundItemsByCategory(category)
    }

    fun getFoundItemsByClaimStatus(isClaimed: Boolean): Flow<List<FoundItem>> {
        return foundItemDao.getFoundItemsByClaimStatus(isClaimed)
    }

    suspend fun markItemAsClaimed(itemId: Long, claimedBy: String) {
        foundItemDao.updateFoundItemClaimStatus(itemId, true, claimedBy)
    }

    suspend fun markItemAsUnclaimed(itemId: Long) {
        foundItemDao.updateFoundItemClaimStatus(itemId, false, null)
    }
}
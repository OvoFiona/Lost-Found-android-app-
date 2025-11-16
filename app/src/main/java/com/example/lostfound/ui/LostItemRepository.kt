package com.example.lostfound.ui

import com.example.lostfound.database.LostItemDao
import com.example.lostfound.database.LostItem
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class LostItemRepository @Inject constructor(
    private val lostItemDao: LostItemDao
) {

    suspend fun reportLostItem(item: LostItem): Long {
        return lostItemDao.insertLostItem(item)
    }

    suspend fun updateLostItem(item: LostItem) {
        lostItemDao.updateLostItem(item)
    }

    suspend fun deleteLostItem(item: LostItem) {
        lostItemDao.deleteLostItem(item)
    }

    fun getAllLostItems(): Flow<List<LostItem>> {
        return lostItemDao.getAllLostItems()
    }

    suspend fun getLostItemById(itemId: Long): LostItem? {
        return lostItemDao.getLostItemById(itemId)
    }

    fun getLostItemsByUser(email: String): Flow<List<LostItem>> {
        return lostItemDao.getLostItemsByUser(email)
    }

    fun searchLostItems(query: String): Flow<List<LostItem>> {
        return lostItemDao.searchLostItems(query)
    }

    fun getLostItemsByCategory(category: String): Flow<List<LostItem>> {
        return lostItemDao.getLostItemsByCategory(category)
    }

    fun getLostItemsByStatus(isFound: Boolean): Flow<List<LostItem>> {
        return lostItemDao.getLostItemsByStatus(isFound)
    }

    suspend fun markItemAsFound(itemId: Long) {
        lostItemDao.updateLostItemStatus(itemId, true)
    }

    suspend fun markItemAsLost(itemId: Long) {
        lostItemDao.updateLostItemStatus(itemId, false)
    }
}
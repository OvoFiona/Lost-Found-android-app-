package com.example.lostfound.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.lostfound.database.FoundItemDao
import com.example.lostfound.database.LostItemDao
import com.example.lostfound.database.UserDao
import com.example.lostfound.database.FoundItem
import com.example.lostfound.database.LostItem
import com.example.lostfound.database.User

@Database(
    entities = [User::class, LostItem::class, FoundItem::class],
    version = 1,
    exportSchema = false
)
abstract class LostFoundDatabase : RoomDatabase() {

    abstract fun userDao(): UserDao
    abstract fun lostItemDao(): LostItemDao
    abstract fun foundItemDao(): FoundItemDao

    companion object {
        @Volatile
        private var INSTANCE: LostFoundDatabase? = null

        fun getInstance(context: Context): LostFoundDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    LostFoundDatabase::class.java,
                    "lost_found_database"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
package com.example.lostfound.ui

import android.content.Context
import com.example.lostfound.database.LostFoundDatabase
import com.example.lostfound.database.FoundItemDao
import com.example.lostfound.database.LostItemDao
import com.example.lostfound.database.UserDao
import com.example.lostfound.ui.FoundItemRepository
import com.example.lostfound.ui.LostItemRepository
import com.example.lostfound.ui.UserRepository
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): LostFoundDatabase {
        return LostFoundDatabase.getInstance(context)
    }

    @Provides
    @Singleton
    fun provideUserDao(database: LostFoundDatabase): UserDao {
        return database.userDao()
    }

    @Provides
    @Singleton
    fun provideLostItemDao(database: LostFoundDatabase): LostItemDao {
        return database.lostItemDao()
    }

    @Provides
    @Singleton
    fun provideFoundItemDao(database: LostFoundDatabase): FoundItemDao {
        return database.foundItemDao()
    }

    @Provides
    @Singleton
    fun provideUserRepository(userDao: UserDao): UserRepository {
        return UserRepository(userDao)
    }

    @Provides
    @Singleton
    fun provideLostItemRepository(lostItemDao: LostItemDao): LostItemRepository {
        return LostItemRepository(lostItemDao)
    }

    @Provides
    @Singleton
    fun provideFoundItemRepository(foundItemDao: FoundItemDao): FoundItemRepository {
        return FoundItemRepository(foundItemDao)
    }
}
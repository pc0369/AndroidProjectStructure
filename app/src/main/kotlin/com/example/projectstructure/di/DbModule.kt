package com.example.projectstructure.di

import android.content.Context
import androidx.room.Room
import com.example.projectstructure.core.AppConstants.DATABASE_NAME
import com.example.projectstructure.data.db.AppDatabase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object DbModule {

    @Provides
    @Singleton
    fun provideAppDatabase(@ApplicationContext context: Context): AppDatabase {
        return Room.databaseBuilder(
            context,
            AppDatabase::class.java,
            DATABASE_NAME
        )
            .fallbackToDestructiveMigration(true)
        .build()
    }

    // Example of providing a DAO
    @Provides
    @Singleton
    fun provideUserDao(db: AppDatabase) = db.userDao()
}

package com.example.projectstructure.data.db

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.projectstructure.data.db.dao.UserDao
import com.example.projectstructure.data.db.entities.UserEntity

@Database(
    entities = [UserEntity::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun userDao(): UserDao
}

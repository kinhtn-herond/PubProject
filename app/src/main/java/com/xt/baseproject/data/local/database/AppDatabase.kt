package com.xt.baseproject.data.local.database

import androidx.room.Database
import androidx.room.RoomDatabase
import com.xt.baseproject.data.local.database.dao.TestDao
import com.xt.baseproject.data.local.database.model.TestEntity

@Database(
    entities = [TestEntity::class],
    version = 1,
    exportSchema = false,
)
abstract class AppDatabase: RoomDatabase() {
    abstract fun testDao(): TestDao
}

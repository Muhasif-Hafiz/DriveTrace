package com.drivetrace.app.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.drivetrace.app.data.local.dao.SessionDao
import com.drivetrace.app.data.local.entity.LocationPointEntity
import com.drivetrace.app.data.local.entity.SessionEntity

@Database(
    entities = [SessionEntity::class, LocationPointEntity::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun getSessionDao(): SessionDao
}
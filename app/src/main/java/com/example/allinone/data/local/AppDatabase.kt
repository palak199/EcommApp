package com.example.allinone.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.allinone.data.local.entity.CartObject
import com.example.allinone.data.local.CartDao

@Database(entities = [CartObject::class], version = 1,     exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun getDao(): CartDao
}
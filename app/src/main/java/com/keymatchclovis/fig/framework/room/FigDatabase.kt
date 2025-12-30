package com.keymatchclovis.fig.framework.room

import androidx.room.Database
import androidx.room.RoomDatabase
import com.keymatchclovis.fig.framework.room.dao.ProductDao
import com.keymatchclovis.fig.framework.room.entity.Product

const val DATABASE_VERSION = 1;
const val DATABASE_NAME = "fig_db"

@Database(entities = [Product::class], version = DATABASE_VERSION)
abstract class FigDatabase : RoomDatabase() {
    abstract fun productDao(): ProductDao
}
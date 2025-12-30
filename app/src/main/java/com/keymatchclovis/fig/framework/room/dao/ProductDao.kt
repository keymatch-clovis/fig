package com.keymatchclovis.fig.framework.room.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.keymatchclovis.fig.framework.room.entity.Product

@Dao
interface ProductDao {
    @Query("SELECT * FROM product")
    fun getAll(): List<Product>

    @Insert
    fun insert(product: Product)
}
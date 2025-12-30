package com.keymatchclovis.fig.framework.room

import androidx.test.ext.junit.runners.AndroidJUnit4
import com.keymatchclovis.fig.framework.room.dao.ProductDao
import com.keymatchclovis.fig.framework.room.entity.Product
import dagger.hilt.android.testing.HiltAndroidRule
import dagger.hilt.android.testing.HiltAndroidTest
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Rule
import org.junit.Test
import org.junit.runner.RunWith
import javax.inject.Inject

@HiltAndroidTest
@RunWith(AndroidJUnit4::class)
class ProductTest {
    // https://developer.android.com/training/dependency-injection/hilt-testing#ui-test
    @get:Rule
    val hiltRule = HiltAndroidRule(this)

    @Inject
    lateinit var database: FigDatabase
    lateinit var productDao: ProductDao

    @Before
    fun before() {
        hiltRule.inject()

        productDao = database.productDao()
    }

    @Test
    fun createsProduct() {
        val product = Product(id = 1, name = "test")
        productDao.insert(product)

        val products = productDao.getAll()
        assertEquals(1, products.size)
    }
}
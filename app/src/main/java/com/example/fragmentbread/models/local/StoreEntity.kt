package com.example.fragmentbread.models.local

import androidx.room3.Entity
import androidx.room3.PrimaryKey

@Entity(tableName = "STORE_ENTITY")
data class StoreEntity(
    @PrimaryKey val storeId: Int,
    val storeName: String,
    val storeDescription: String,
    val addedTime: Long
)
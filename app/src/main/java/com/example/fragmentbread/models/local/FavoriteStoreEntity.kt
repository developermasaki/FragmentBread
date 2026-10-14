package com.example.fragmentbread.models.local

import androidx.room3.PrimaryKey

data class FavoriteStoreEntity(
    @PrimaryKey val id: Int,
    val storeId: Int,
    val addedTime: Long
)
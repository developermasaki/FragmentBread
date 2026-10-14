package com.example.fragmentbread.models.local

import androidx.room3.Entity
import androidx.room3.ForeignKey
import androidx.room3.ForeignKey.Companion.CASCADE
import androidx.room3.Index
import androidx.room3.PrimaryKey

@Entity(
    tableName = "FAVORITE_STORE_ENTITY",
    indices = [Index(value = ["storeId"], unique = true)],
    foreignKeys = [
        ForeignKey(
            entity = StoreEntity::class,
            parentColumns = ["storeId"],
            childColumns = ["storeId"],
            onDelete = CASCADE
        )
    ]
)
data class FavoriteStoreEntity(
    @PrimaryKey(autoGenerate = true) val id: Int,
    val storeId: Int,
    val addedTime: Long
)
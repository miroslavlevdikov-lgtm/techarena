package com.techarena.hub.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "cart_items")
data class TCHARCartItemEntity(
    @PrimaryKey val id: Int,
    val quantity: Int,
)
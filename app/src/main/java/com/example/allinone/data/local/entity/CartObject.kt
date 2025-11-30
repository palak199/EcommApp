package com.example.allinone.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "cart_object")
data class CartObject(
    @PrimaryKey val productId: Int,
    val name: String,
    val price: Double,
    val qty: Int,
    val thumbnail: String

    )

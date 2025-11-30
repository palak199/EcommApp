package com.example.allinone.domain.model

import kotlinx.serialization.Serializable

data class Product(
    val id: Int,
    val name: String,
    val price: Double,
    val thumbnail: String,
    var quantity: Int
)

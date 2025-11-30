package com.example.allinone.data.remote

import kotlinx.serialization.Serializable

data class ProductDTO(
    val id: Int,
    val title: String,
    val price: Double,
    val thumbnail: String
)

data class ProductDataResponse(
    val products: List<ProductDTO>,
    val total: Int,
    val skip: Int,
    val limit: Int
)
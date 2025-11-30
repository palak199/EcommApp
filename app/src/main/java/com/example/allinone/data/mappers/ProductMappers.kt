package com.example.allinone.data.mappers

import com.example.allinone.data.remote.ProductDTO
import com.example.allinone.domain.model.Product

    fun ProductDTO.toProduct(): Product = Product(
        id = id,
        name = title,
        price = price,
        thumbnail = thumbnail,
        quantity = 0
    )


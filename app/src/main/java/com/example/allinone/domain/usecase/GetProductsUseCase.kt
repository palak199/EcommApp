package com.example.allinone.domain.usecase

import androidx.paging.PagingData
import androidx.paging.map
import com.example.allinone.data.repository.CartRepository
import com.example.allinone.data.repository.ProductRepository
import com.example.allinone.domain.model.Product
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.distinctUntilChanged
import javax.inject.Inject

class GetProductsUseCase @Inject constructor(
    private val productRepo: ProductRepository,
) {
     operator fun invoke(): Flow<PagingData<Product>> = productRepo.getProducts()
    }

package com.example.allinone.data.repository

import androidx.paging.Pager
import androidx.paging.PagingConfig
import androidx.paging.PagingData
import com.example.allinone.data.remote.ProductApiService
import com.example.allinone.data.remote.ProductPagingSource
import com.example.allinone.domain.model.Product
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class ProductRepository @Inject constructor(val api: ProductApiService) {

     fun getProducts(): Flow<PagingData<Product>> {
        return Pager(
            config = PagingConfig(
                pageSize = 10,
                initialLoadSize = 10
            ),
            pagingSourceFactory = { ProductPagingSource(api)}
        ).flow
    }

}
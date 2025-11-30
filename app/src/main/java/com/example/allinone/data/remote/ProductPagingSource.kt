package com.example.allinone.data.remote

import android.graphics.pdf.LoadParams
import android.util.Log
import androidx.paging.PagingSource
import androidx.paging.PagingState
import com.example.allinone.data.mappers.toProduct
import com.example.allinone.domain.model.Product
import okio.IOException
import retrofit2.HttpException
import retrofit2.http.HTTP
import java.lang.Exception
import javax.inject.Inject

class ProductPagingSource @Inject constructor(val apiService: ProductApiService): PagingSource<Int, Product>() {
    override fun getRefreshKey(state: PagingState<Int, Product>): Int? {
        return state.anchorPosition
    }

    override suspend fun load(params: PagingSource.LoadParams<Int>): LoadResult<Int, Product> {
        try {
            val currentPage = params.key ?: 0
            val resp = apiService.getProducts(currentPage, params.loadSize)
            val prev = if (currentPage == 0) null else currentPage - 1
            val next =
                if (resp.products.isEmpty() || params.loadSize + currentPage >= resp.total) null else currentPage + 1
            return LoadResult.Page(data = resp.products.map { it.toProduct() }, prevKey = prev, nextKey = next)

        } catch(e: IOException) {
            Log.e("All in one", "Error in getting products, IO exception: ${e.toString()}")
            return LoadResult.Error(e)

        } catch(e: HttpException) {
            Log.e("All in one", "Error in getting products, IO exception: ${e.toString()}")
            return LoadResult.Error(e)

        } catch(e: Exception) {
            Log.e("All in one", "Error in getting products, IO exception: ${e.toString()}")
            return LoadResult.Error(e)
        }
    }
}


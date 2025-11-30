package com.example.allinone.presentation.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.paging.PagingData
import androidx.paging.cachedIn
import androidx.paging.map
import com.example.allinone.data.local.entity.CartObject
import com.example.allinone.domain.model.Product
import com.example.allinone.domain.usecase.AddToCartUseCase
import com.example.allinone.domain.usecase.GetCartUseCase
import com.example.allinone.domain.usecase.GetProductsUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ProductListViewModel @Inject constructor(
    val addToCartUseCase: AddToCartUseCase,
    val getCartUseCase: GetCartUseCase,
    val getProductsUseCase: GetProductsUseCase): ViewModel() {


    private var _cartSum = MutableStateFlow(0.0)
    val cartSum = _cartSum.asStateFlow()
    init {
        viewModelScope.launch {
            getCartUseCase.getCartSum().collect { _cartSum.value = it }
        }
        // getCartUseCase.getCartSum().collect { cartSum.value = it }
    }

    val cachedProds = getProductsUseCase.invoke().cachedIn(viewModelScope)
    val products = combine(
        cachedProds,   // PagingData<Product> (already created once)
        getCartUseCase.invoke()        // Flow<List<CartObject>>
    ) { pagingData, cartItems ->

        val cartMap = cartItems.associateBy({ it.productId }, { it.qty })

        pagingData.map { product ->    // 🟢 Mapping after data is stable
            product.copy(quantity = cartMap[product.id] ?: 0)
        }
    }.cachedIn(viewModelScope)         // 🟢 Now entire FINAL flow is cached

    private suspend fun addToCart(productId:Int, productName: String, price: Double, thumbnail: String) = addToCartUseCase.invoke(productId, productName, price, thumbnail)

    fun onClickAddToCart(product: Product) {
        Log.d("plk", "ProductListViewModel: onClickAddToCart")
        viewModelScope.launch {
            addToCart(product.id, product.name, product.price, product.thumbnail)
        }
    }
}


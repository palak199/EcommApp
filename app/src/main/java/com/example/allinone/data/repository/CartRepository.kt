package com.example.allinone.data.repository

import android.util.Log
import com.example.allinone.data.local.CartDao
import com.example.allinone.data.local.entity.CartObject
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.collect
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class CartRepository @Inject constructor(val dao: CartDao) {
    fun getCartItems(): Flow<List<CartObject>> = dao.getCartItems()
    suspend fun addToCart(cartObject: CartObject) {
        try {
            Log.d("plk", "CartRepository: addToCart")
            dao.addToCart(cartObject)
        } catch (e: Exception) {
            Log.e("plk", "Error adding to cart: ${e.message}", e)
            throw e
        }

    }
    suspend fun updateQuantity(productId: Int, qty: Int) = coroutineScope {
        val currentQty = dao.getCartItem(productId).qty
        if(currentQty+qty <= 0) dao.deleteCartItem(productId)
        dao.updateQuantity(productId, qty+currentQty)

    }
    fun getCartValue(): Flow<Double> {
        return dao.getCartItems()
            .map { items ->
                items.sumOf { it.price * it.qty }
            }
    }

}
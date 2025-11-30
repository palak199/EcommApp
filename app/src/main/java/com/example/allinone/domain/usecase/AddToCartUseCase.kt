package com.example.allinone.domain.usecase

import android.util.Log
import com.example.allinone.data.local.entity.CartObject
import com.example.allinone.data.repository.CartRepository
import javax.inject.Inject

class AddToCartUseCase @Inject constructor(val repo: CartRepository) {
    suspend operator fun invoke(productId: Int, productName: String, price: Double, thumbnail: String) {
        try {
            Log.d("plk", "AddToCartUseCase: invoke")
            repo.addToCart(CartObject(productId, productName, price, 1, thumbnail))
        } catch (e: Exception) {
            Log.e("plk", "Error adding to cart: ${e.message}", e)
            throw e  // Optional: rethrow or handle here
        }
    }

}
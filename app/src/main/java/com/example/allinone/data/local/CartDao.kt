package com.example.allinone.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.allinone.data.local.entity.CartObject
import kotlinx.coroutines.flow.Flow

@Dao
interface CartDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun addToCart(cartObject: CartObject)

    @Query("Select * from cart_object")
    fun getCartItems(): Flow<List<CartObject>>

    @Query("UPDATE cart_object SET qty = :qty WHERE productId = :productId")
    suspend fun updateQuantity(productId: Int, qty: Int)

    @Query("SELECT * FROM cart_object where productId = :id")
    suspend fun getCartItem(id: Int): CartObject

    @Query("Delete from cart_object where productId = :id")
    suspend fun deleteCartItem(id: Int)


}
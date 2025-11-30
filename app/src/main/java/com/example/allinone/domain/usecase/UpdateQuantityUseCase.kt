package com.example.allinone.domain.usecase

import com.example.allinone.data.local.entity.CartObject
import com.example.allinone.data.repository.CartRepository
import javax.inject.Inject

class UpdateQuantityUseCase @Inject constructor(val repo: CartRepository) {
    suspend operator fun invoke(productId: Int, qty: Int) = repo.updateQuantity(productId, qty)

}
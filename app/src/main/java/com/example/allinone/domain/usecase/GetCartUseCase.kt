package com.example.allinone.domain.usecase

import com.example.allinone.data.repository.CartRepository
import javax.inject.Inject

class GetCartUseCase @Inject constructor(val repo: CartRepository) {
     operator fun invoke() = repo.getCartItems()
     fun getCartSum() = repo.getCartValue()
}
package com.example.allinone.presentation.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.allinone.data.local.entity.CartObject
import com.example.allinone.domain.usecase.GetCartUseCase
import com.example.allinone.domain.usecase.UpdateQuantityUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CartListViewModel @Inject constructor(
    private val updateQuantityUseCase: UpdateQuantityUseCase,
    private val getCartItemsUseCase: GetCartUseCase
) : ViewModel() {

    private val _cartUIState = MutableStateFlow(CartUIState())
    val cartUIState = _cartUIState.asStateFlow()

    init {
        loadCartItems()
    }

    fun loadCartItems() {
        viewModelScope.launch {
            _cartUIState.value = _cartUIState.value.copy(isLoading = true)

            try {
                getCartItemsUseCase().collect { items ->
                    _cartUIState.value = _cartUIState.value.copy(
                        isLoading = false,
                        data = items,
                        message = ""
                    )
                }
            } catch (e: Exception) {
                _cartUIState.value = _cartUIState.value.copy(
                    isLoading = false,
                    message = e.message ?: "Error loading items"
                )
            }
        }
    }

    fun onClickAdd(productId: Int) {
        viewModelScope.launch {
            updateQuantityUseCase(productId, 1)
        }
    }

    fun onClickReduce(productId: Int) {
        viewModelScope.launch {
            updateQuantityUseCase(productId, -1)
        }
    }
}

data class CartUIState(
    val isLoading: Boolean = false,
    val data: List<CartObject> = emptyList(),
    val message: String = ""
)
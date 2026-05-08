package com.techarena.hub.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.techarena.hub.data.repository.TCHARCartRepository
import com.techarena.hub.data.repository.TCHARProductRepository
import com.techarena.hub.ui.state.TCHARCartItemUiState
import com.techarena.hub.ui.state.TCHARDataUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.launch

class TCHARCartViewModel(
    private val cartRepository: TCHARCartRepository,
    private val productRepository: TCHARProductRepository,
) : ViewModel() {
    private val _cartItemsState =
        MutableStateFlow<TCHARDataUiState<List<TCHARCartItemUiState>>>(TCHARDataUiState.Initial)
    val cartItemsState: StateFlow<TCHARDataUiState<List<TCHARCartItemUiState>>>
        get() = _cartItemsState.asStateFlow()

    private val _totalPrice = MutableStateFlow<Double>(0.0)
    val totalPrice: StateFlow<Double>
        get() = _totalPrice.asStateFlow()

    init {
        observeCartItems()
    }

    private fun observeCartItems() {
        viewModelScope.launch {
            combine(
                cartRepository.observeAll(),
                productRepository.observeAll()
            ) { cartItems, products ->

                val productsMap = products.associateBy { it.id }

                val uiItems = cartItems.mapNotNull { cartItem ->
                    productsMap[cartItem.id]?.let { product ->
                        TCHARCartItemUiState(
                            productId = product.id,
                            productTitle = product.title,
                            productPrice = product.price,
                            quantity = cartItem.quantity,
                            productImageUrl = product.imageUrl,
                        )
                    }
                }

                if (uiItems.isEmpty()) TCHARDataUiState.Empty
                else {
                    _totalPrice.value = calculateTotalPrice(uiItems)
                    TCHARDataUiState.Populated(uiItems)
                }
            }.collect { state ->
                _cartItemsState.value = state
            }
        }
    }

    fun incrementProductInCart(productId: Int) {
        viewModelScope.launch {
            cartRepository.incrementQuantity(productId)
        }
    }

    fun deleteFromCart(productId: Int) {
        viewModelScope.launch {
            cartRepository.deleteById(productId)
        }
    }

    fun decrementItemInCart(productId: Int) {
        viewModelScope.launch {
            productRepository.getById(productId)?.let { product ->
                cartRepository.decrementProductQuantityOrRemove(product)
            }
        }
    }

    private fun calculateTotalPrice(items: List<TCHARCartItemUiState>): Double = items.sumOf { item ->
        item.productPrice * item.quantity
    }
}
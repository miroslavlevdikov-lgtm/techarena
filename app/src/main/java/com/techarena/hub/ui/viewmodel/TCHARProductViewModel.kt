package com.techarena.hub.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.techarena.hub.data.model.Product
import com.techarena.hub.data.repository.TCHARCartRepository
import com.techarena.hub.data.repository.TCHARProductRepository
import com.techarena.hub.ui.state.TCHARDataUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class TCHARProductViewModel(
    private val productRepository: TCHARProductRepository,
    private val cartRepository: TCHARCartRepository,
) : ViewModel() {
    private val _productsState = MutableStateFlow<TCHARDataUiState<List<Product>>>(TCHARDataUiState.Initial)
    val productsState: StateFlow<TCHARDataUiState<List<Product>>>
        get() = _productsState.asStateFlow()

    init {
        observeProducts()
    }

    private fun observeProducts() {
        viewModelScope.launch {
            productRepository.observeAll().collect { products ->
                _productsState.update { TCHARDataUiState.from(products) }
            }
        }
    }

    fun addToCart(productId: Int) {
        viewModelScope.launch {
            val products = _productsState.value
            if (products is TCHARDataUiState.Populated) {
                val product = products.data.find { it.id == productId } ?: return@launch
                cartRepository.incrementProductQuantityOrAdd(product)
            }
        }
    }
}
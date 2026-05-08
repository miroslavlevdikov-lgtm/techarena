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

class TCHARProductDetailsViewModel(
    private val productRepository: TCHARProductRepository,
    private val cartRepository: TCHARCartRepository,
) : ViewModel() {
    private val _productDetailState =
        MutableStateFlow<TCHARDataUiState<Product>>(TCHARDataUiState.Initial)
    val productDetailsState: StateFlow<TCHARDataUiState<Product>>
        get() = _productDetailState.asStateFlow()

    fun observeProductDetails(productId: Int) {
        viewModelScope.launch {
            productRepository.observeById(productId).collect { product ->
                _productDetailState.update {
                    TCHARDataUiState.from(product)
                }
            }
        }
    }

    fun addProductToCart() {
        viewModelScope.launch {
            val state = _productDetailState.value
            if (state is TCHARDataUiState.Populated) {
                cartRepository.incrementProductQuantityOrAdd(state.data)
            }
        }
    }
}
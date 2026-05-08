package com.techarena.hub.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.techarena.hub.data.repository.TCHARCartRepository
import com.techarena.hub.ui.state.TCHARDataUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class TCHARAppViewModel(
    private val cartRepository: TCHARCartRepository,
) : ViewModel() {
    private val _cartPopulatedState =
        MutableStateFlow<TCHARDataUiState<Unit>>(TCHARDataUiState.Initial)
    val cartPopulatedState: StateFlow<TCHARDataUiState<Unit>>
        get() = _cartPopulatedState.asStateFlow()

    private val _itemsInCartState = MutableStateFlow<Int>(0)
    val itemsInCartState: StateFlow<Int>
        get() = _itemsInCartState.asStateFlow()

    init {
        observeCart()
    }

    private fun observeCart() {
        viewModelScope.launch {
            cartRepository.observeAll().collect { items ->
                _cartPopulatedState.update {
                    if (items.isNotEmpty()) {
                        TCHARDataUiState.Populated(Unit)
                    } else {
                        TCHARDataUiState.Empty
                    }
                }
                _itemsInCartState.update { items.sumOf { it.quantity } }
            }
        }
    }

    fun clearCart() {
        viewModelScope.launch {
            cartRepository.deleteAll()
        }
    }
}
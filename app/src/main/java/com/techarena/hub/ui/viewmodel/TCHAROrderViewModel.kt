package com.techarena.hub.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.techarena.hub.data.entity.TCHAROrderEntity
import com.techarena.hub.data.repository.TCHAROrderRepository
import com.techarena.hub.ui.state.TCHARDataUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

class TCHAROrderViewModel(
    private val orderRepository: TCHAROrderRepository,
) : ViewModel() {
    private val _ordersState =
        MutableStateFlow<TCHARDataUiState<List<TCHAROrderEntity>>>(TCHARDataUiState.Initial)
    val ordersState: StateFlow<TCHARDataUiState<List<TCHAROrderEntity>>>
        get() = _ordersState.asStateFlow()

    init {
        observeOrders()
    }

    private fun observeOrders() {
        viewModelScope.launch {
            orderRepository.observeAll().collect { orders ->
                _ordersState.update { TCHARDataUiState.from(orders) }
            }
        }
    }

    fun deleteOrder(orderNumber: String) {
        viewModelScope.launch {
            orderRepository.deleteByNumber(orderNumber)
        }
    }
}
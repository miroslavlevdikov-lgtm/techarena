package com.techarena.hub.ui.state

import androidx.annotation.DrawableRes

data class TCHARCartItemUiState(
    val productId: Int,
    val productTitle: String,
    val productPrice: Double,
    val quantity: Int,
    @field:DrawableRes val productImageRes: Int? = null,
)
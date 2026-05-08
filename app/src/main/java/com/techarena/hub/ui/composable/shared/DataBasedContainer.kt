package com.techarena.hub.ui.composable.shared

import androidx.compose.foundation.layout.Box
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.techarena.hub.ui.state.TCHARDataUiState

@Composable
fun <T> DataBasedContainer(
    modifier: Modifier = Modifier,
    dataState: TCHARDataUiState<T>,
    dataPopulated: @Composable (() -> Unit),
    dataEmpty: @Composable (() -> Unit),
    dataInitial: @Composable (() -> Unit) = {},
) {
    Box(modifier = modifier) {
        when (dataState) {
            is TCHARDataUiState.Populated -> {
                dataPopulated()
            }

            TCHARDataUiState.Empty -> {
                dataEmpty()
            }

            TCHARDataUiState.Initial -> {
                dataInitial()
            }
        }
    }
}
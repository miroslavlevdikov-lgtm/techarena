package com.techarena.hub.ui.state

sealed class TCHARDataUiState<out T> {

    object Initial : TCHARDataUiState<Nothing>()
    object Empty : TCHARDataUiState<Nothing>()

    data class Populated<T : Any>(val data: T) : TCHARDataUiState<T>()

    companion object {

        fun <T> from(list: List<T>) = if (list.isEmpty()) Empty else Populated(list)

        fun <T : Any> from(data: T?): TCHARDataUiState<T> = if (data == null) Empty else Populated(data)
    }
}
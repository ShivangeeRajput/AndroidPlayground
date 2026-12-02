package com.example.androidplayground.ui.stocks

import com.example.androidplayground.domain.model.Stock

sealed interface StockListUiState {
    data object Loading : StockListUiState
    data object Empty : StockListUiState
    data class Success(val stocks: List<Stock>) : StockListUiState
    data class Error(val message: String) : StockListUiState
}

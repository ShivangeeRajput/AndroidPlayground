package com.example.androidplayground.domain.repository

import com.example.androidplayground.domain.model.Stock

interface StockRepository {
    suspend fun getStocks(): Result<List<Stock>>
}

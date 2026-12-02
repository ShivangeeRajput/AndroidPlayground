package com.example.androidplayground.domain.repository

import com.example.androidplayground.domain.model.Stock
import kotlinx.coroutines.flow.Flow

interface PriceRepository {
    /** Emits the latest price per symbol for [stocks], starting immediately. */
    fun observePrices(stocks: List<Stock>): Flow<Map<String, Double>>
}

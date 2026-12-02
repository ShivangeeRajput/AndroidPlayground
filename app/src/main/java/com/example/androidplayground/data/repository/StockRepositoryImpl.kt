package com.example.androidplayground.data.repository

import com.example.androidplayground.core.safeCall
import com.example.androidplayground.data.mapper.toDomain
import com.example.androidplayground.data.remote.StockApiService
import com.example.androidplayground.domain.model.Stock
import com.example.androidplayground.domain.repository.StockRepository

class StockRepositoryImpl(private val api: StockApiService) : StockRepository {
    override suspend fun getStocks(): Result<List<Stock>> = safeCall {
        api.getStocks()
            .mapNotNull { it.toDomain() }
            .distinctBy { it.symbol } // Symbols are used as list keys, which must be unique.
    }
}

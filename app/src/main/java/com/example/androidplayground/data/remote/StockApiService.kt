package com.example.androidplayground.data.remote

import com.example.androidplayground.data.remote.dto.StockDto
import retrofit2.http.GET

interface StockApiService {
    @GET("stocks")
    suspend fun getStocks(): List<StockDto>
}

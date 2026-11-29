package com.example.androidplayground.stocks.repo

import com.example.androidplayground.stocks.ApiServicee
import com.example.androidplayground.stocks.data.Products
import com.example.androidplayground.stocks.data.ProductsResponse
import com.example.androidplayground.stocks.data.RetrofitClient

class ProductsRepository(
    private val apiService: ApiServicee = RetrofitClient.apiService
) {
    suspend fun getProducts(query: String): ProductsResponse =
        apiService.getProducts(query)

    suspend fun getProductsById(id: Int): Products =
        apiService.getProductsById(id)
}

package com.example.androidplayground.stocks

import com.example.androidplayground.stocks.data.Products
import com.example.androidplayground.stocks.data.ProductsResponse
import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface ApiServicee {
    @GET("products/search")
    suspend fun getProducts(
        @Query("q") query: String
    ): ProductsResponse

    @GET("products/{id}")
    suspend fun getProductsById(
        @Path("id") id: Int
    ): Products
}

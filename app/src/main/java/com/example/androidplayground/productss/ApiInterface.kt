package com.example.androidplayground.productss

import retrofit2.http.GET
import retrofit2.http.Path
import retrofit2.http.Query

interface ApiServicee {
    @GET("products/search")
    suspend fun getProducts(
        @Query("q")  query: String,
        @Query("skip")  skip:Int,
        @Query("limit")  limit:Int = 20,
    ): ProductsResponse

    @GET("products/{id}")
    suspend fun getProductDetails(
        @Path("id") id:Int
    ): Productss
}

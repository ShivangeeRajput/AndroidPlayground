package com.example.androidplayground.productss

import com.example.androidplayground.core.safeCall
import retrofit2.http.Query

class ProductsRepository(
    private val apiServicee: ApiServicee
) {
    suspend fun getProducts(query: String,skip:Int) =
        safeCall { apiServicee.getProducts(query,skip) }


    suspend fun getProductDetails(id:Int) =
        safeCall { apiServicee.getProductDetails(id) }

}
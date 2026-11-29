package com.example.androidplayground.stocks.data

import com.example.androidplayground.stocks.ApiServicee
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {
    val apiService: ApiServicee by lazy{
        Retrofit.Builder()
            .baseUrl("https://dummyjson.com/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ApiServicee::class.java)
    }
}
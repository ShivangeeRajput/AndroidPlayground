package com.example.androidplayground.productss

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofittClient{
    val apiServicee: ApiServicee by lazy{
        Retrofit.Builder()
            .baseUrl("https://dummyjson.com/")
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ApiServicee::class.java)
    }
}


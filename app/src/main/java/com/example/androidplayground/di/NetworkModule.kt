package com.example.androidplayground.di

import com.example.androidplayground.data.remote.FakeStockInterceptor
import com.example.androidplayground.data.remote.RetrofitClient
import com.example.androidplayground.data.remote.StockApiService
import okhttp3.logging.HttpLoggingInterceptor
import org.koin.dsl.module
import retrofit2.Retrofit

val networkModule = module {
    single {
        val logging = HttpLoggingInterceptor().setLevel(HttpLoggingInterceptor.Level.BASIC)
        // Order matters: the fake interceptor ends the chain, so it goes last.
        RetrofitClient.create(logging, FakeStockInterceptor())
    }
    single<StockApiService> { get<Retrofit>().create(StockApiService::class.java) }
}

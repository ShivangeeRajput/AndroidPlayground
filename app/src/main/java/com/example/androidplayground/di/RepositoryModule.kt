package com.example.androidplayground.di

import com.example.androidplayground.data.repository.MockPriceRepository
import com.example.androidplayground.data.repository.StockRepositoryImpl
import com.example.androidplayground.domain.repository.PriceRepository
import com.example.androidplayground.domain.repository.StockRepository
import org.koin.dsl.module

val repositoryModule = module {
    single<StockRepository> { StockRepositoryImpl(get()) }
    single<PriceRepository> { MockPriceRepository() }
}

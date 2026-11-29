package com.example.androidplayground.di

import com.example.androidplayground.stocks.repo.ProductsRepository
import com.example.androidplayground.stocks.vm.ProductsViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val appModule = module {
    single { ProductsRepository() }
    viewModelOf(::ProductsViewModel)
}

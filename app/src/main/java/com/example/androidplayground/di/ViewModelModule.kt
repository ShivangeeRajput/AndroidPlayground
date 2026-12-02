package com.example.androidplayground.di

import com.example.androidplayground.ui.stocks.StockListViewModel
import org.koin.core.module.dsl.viewModelOf
import org.koin.dsl.module

val viewModelModule = module {
    viewModelOf(::StockListViewModel)
}

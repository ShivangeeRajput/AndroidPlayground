package com.example.androidplayground.ui.stocks.components

import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.HorizontalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.androidplayground.domain.model.Stock

@Composable
fun StockList(
    stocks: List<Stock>,
    priceOf: (Stock) -> Double,
    modifier: Modifier = Modifier,
) {
    LazyColumn(modifier) {
        items(stocks, key = { it.symbol }) { stock ->
            StockRow(stock, price = { priceOf(stock) })
            HorizontalDivider()
        }
    }
}

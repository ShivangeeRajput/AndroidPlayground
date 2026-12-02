package com.example.androidplayground.ui.stocks.components

import androidx.compose.material3.ListItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.androidplayground.domain.model.Stock

@Composable
fun StockRow(stock: Stock, price: () -> Double, modifier: Modifier = Modifier) {
    ListItem(
        modifier = modifier,
        leadingContent = { StockIcon(stock) },
        headlineContent = { Text(stock.name) },
        supportingContent = { Text(stock.symbol) },
        trailingContent = { StockPrice(price) },
    )
}

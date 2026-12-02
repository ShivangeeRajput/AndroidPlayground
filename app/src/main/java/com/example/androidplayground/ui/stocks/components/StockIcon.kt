package com.example.androidplayground.ui.stocks.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.example.androidplayground.domain.model.Stock

private val iconColors = listOf(
    Color(0xFF1565C0), Color(0xFF2E7D32), Color(0xFF6A1B9A),
    Color(0xFFC62828), Color(0xFF00695C), Color(0xFFAD4E00),
)

@Composable
fun StockIcon(stock: Stock, modifier: Modifier = Modifier) {
    // Colour is derived from the symbol, so a stock keeps the same colour across recompositions.
    val color = iconColors[stock.symbol.hashCode().mod(iconColors.size)]
    Box(
        modifier = modifier.size(44.dp).background(color, CircleShape),
        contentAlignment = Alignment.Center,
    ) {
        Text(stock.name.take(1), color = Color.White, style = MaterialTheme.typography.titleMedium)
    }
}

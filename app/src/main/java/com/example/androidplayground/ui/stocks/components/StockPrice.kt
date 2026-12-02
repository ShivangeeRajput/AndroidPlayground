package com.example.androidplayground.ui.stocks.components

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import java.text.NumberFormat
import java.util.Locale

/**
 * Takes a lambda so the price is read here and nowhere higher up.
 * derivedStateOf recomposes this only when this stock's own price changes.
 */
@Composable
fun StockPrice(price: () -> Double, modifier: Modifier = Modifier) {
    val value by remember(price) { derivedStateOf(price) }
    Text(formatPrice(value), modifier = modifier, style = MaterialTheme.typography.titleMedium)
}

private fun formatPrice(price: Double): String =
    NumberFormat.getCurrencyInstance(Locale.forLanguageTag("en-IN")).format(price)

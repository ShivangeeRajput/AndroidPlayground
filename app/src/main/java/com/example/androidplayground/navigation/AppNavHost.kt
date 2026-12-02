package com.example.androidplayground.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.androidplayground.ui.stocks.StockListScreen

private const val STOCKS_ROUTE = "stocks"

@Composable
fun AppNavHost(modifier: Modifier = Modifier) {
    val navController = rememberNavController()
    NavHost(navController, startDestination = STOCKS_ROUTE, modifier = modifier) {
        composable(STOCKS_ROUTE) { StockListScreen() }
    }
}

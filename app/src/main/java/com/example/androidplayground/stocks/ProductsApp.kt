package com.example.androidplayground.stocks

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.LifecycleStartEffect
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.androidplayground.stocks.screen.ProductDetailScreen
import com.example.androidplayground.stocks.screen.ProductsScreen
import com.example.androidplayground.stocks.vm.ProductsViewModel
import org.koin.androidx.compose.koinViewModel

// Ek hi ViewModel dono screens ke liye, isliye polling bhi ek hi
@Composable
fun ProductsApp(
    modifier: Modifier = Modifier,
    viewModel: ProductsViewModel = koinViewModel()
) {
    val navController = rememberNavController()

    // App saamne aaye to start, background mein jaye to stop
    LifecycleStartEffect(viewModel) {
        viewModel.startPolling()
        onStopOrDispose { viewModel.stopPolling() }
    }

    NavHost(navController, startDestination = "list", modifier = modifier) {
        composable("list") {
            ProductsScreen(viewModel, onClick = { navController.navigate("detail/$it") })
        }
        composable("detail/{id}") { entry ->
            val id = entry.arguments?.getString("id")?.toInt()
            ProductDetailScreen(viewModel.products.find { it.id == id })
        }
    }
}

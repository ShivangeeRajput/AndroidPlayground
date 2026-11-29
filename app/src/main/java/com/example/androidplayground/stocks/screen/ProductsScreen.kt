package com.example.androidplayground.stocks.screen

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ListItem
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.key
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.androidplayground.stocks.data.Products
import com.example.androidplayground.stocks.vm.ProductsViewModel
import org.koin.androidx.compose.koinViewModel

@Composable
fun ProductsScreen(
    viewModel: ProductsViewModel,
    onClick: (Int) -> Unit,
) {
    Column(Modifier.fillMaxSize()) {
        OutlinedTextField(
            value = viewModel.query,
            onValueChange = { viewModel.search(it) },
            modifier = Modifier.fillMaxWidth().padding(16.dp),
            label = { Text("Search") }
        )

        if (viewModel.isLoading) CircularProgressIndicator()
        if (viewModel.isError) Text("Could not refresh", color = MaterialTheme.colorScheme.error)

        LazyColumn {
            items(viewModel.products, key = { it.id }) { product ->
                ListItem(
                    headlineContent = { Text(product.title) },
                    supportingContent = { Text(product.price) },
                    modifier = Modifier.clickable { onClick(product.id) }
                )
            }
        }
    }
}

@Composable
fun ProductDetailScreen(product: Products?) {
    Column(Modifier.padding(16.dp)) {
        if (product == null) {
            CircularProgressIndicator()
        } else {
            Text(product.title, style = MaterialTheme.typography.headlineMedium)
            Text(product.description)
        }
    }
}

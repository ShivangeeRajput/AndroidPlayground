package com.example.androidplayground.productss

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.material3.ListItem
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import org.koin.androidx.compose.koinViewModel


@Composable
fun ProductsScreen(
    onClick : (Int)-> Unit,
    viewModel: Productsviewmodel = koinViewModel()
) {

    Column(modifier = Modifier.fillMaxSize()) {

        OutlinedTextField(
            value = viewModel.query,
            onValueChange = {viewModel.search(it)},
            label = { Text("Search here") },
            modifier= Modifier.fillMaxWidth().padding(12.dp)
        )

        LazyColumn(modifier = Modifier.weight(1f)) {
           itemsIndexed(viewModel.productss) { index, products ->
               ListItem(
                   modifier = Modifier.clickable(onClick = {onClick(products.id)}),
                   headlineContent = {Text(products.title)},
                   supportingContent = {Text(products.description)},
               )

               if (index == viewModel.productss.lastIndex){
                   LaunchedEffect(viewModel.productss.size) {
                       viewModel.loadMore()
                   }
               }
           }
        }

        when
        {
            viewModel.isLoading -> Text("pls wait loading")
            viewModel.isError -> Text("something went wrong")
        }

    }
}

// Detail screen: ek product dikhata hai
@Composable
fun ProductDetailScreen(
    id: Int,
    viewModel: Productsviewmodel = koinViewModel()
) {
    LaunchedEffect(id) {
        viewModel.fetchProductDetail(id)
    }

    val product = viewModel.productDetail
    when {
        product != null -> Column(modifier = Modifier.padding(12.dp)) {
            Text(product.title)
            Text(product.description)
            Text("$${product.price}")
        }
        viewModel.isError -> Text("something went wrong")
        else -> Text("pls wait loading")
    }
}

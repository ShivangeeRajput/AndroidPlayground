package com.example.androidplayground.stocks.data

data class Products(
    val id: Int,
    val title: String,
    val description: String,
    val price: String,
)

data class ProductsResponse(
    val products: List<Products>,
)

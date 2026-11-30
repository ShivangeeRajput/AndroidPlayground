package com.example.androidplayground.productss


data class Productss(
    val id:Int,
    val title: String,
    val description:String,
    val price: String
)

data class ProductsResponse(
    val products: List<Productss>,
    val total : Int
)
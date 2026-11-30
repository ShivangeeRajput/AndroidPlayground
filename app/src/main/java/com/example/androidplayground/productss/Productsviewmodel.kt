package com.example.androidplayground.productss

import android.view.View
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.compose.runtime.setValue
import androidx.compose.runtime.getValue
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.onSuccess

class Productsviewmodel(
    private val repository: ProductsRepository
): ViewModel() {

    var productss by mutableStateOf<List<Productss>>(emptyList())
        private set

    var productDetail by mutableStateOf<Productss?>(null)
    var query by mutableStateOf("")
    var isLoading by mutableStateOf(false)
        private set
    var isError by mutableStateOf(false)
        private set

    var total = 0
    var job: Job? = null

    init {
        load()
    }

    fun load(){
       job = viewModelScope.launch {
            fetchProducts()
        }
    }

    fun loadMore(){
        if (isLoading || isError || productss.size >= total) return
            load()
    }


    fun search(text:String){
        job?.cancel()
        total=0
        productss= emptyList()
        job = null
        query = text
        isLoading = true
        isError = false
        job = viewModelScope.launch {
            delay(400)
            fetchProducts()
        }
    }

    suspend fun fetchProducts(){
        isLoading = true
        isError = false
        repository.getProducts(query, skip = productss.size)
            .onSuccess{
                productss = productss + it.products
                total = it.total
            }
            .onFailure{
                isError = true
            }
        isLoading = false
    }


    fun fetchProductDetail(id:Int){
        viewModelScope.launch {
            repository.getProductDetails(id)
                .onSuccess { productDetail = it }
                .onFailure { isError = true
        }
    }

}
}
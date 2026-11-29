package com.example.androidplayground.stocks.vm

import android.util.Log
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.androidplayground.stocks.data.Products
import com.example.androidplayground.stocks.repo.ProductsRepository
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class ProductsViewModel(
    private val repository: ProductsRepository
) : ViewModel() {

    var query by mutableStateOf("")
        private set

    var products by mutableStateOf<List<Products>>(emptyList())
        private set

    var isLoading by mutableStateOf(true)
        private set

    var isError by mutableStateOf(false)
        private set

    private var job: Job? = null

    // wait: search ke time debounce ke liye
    fun startPolling(wait: Long = 0) {
        job?.cancel() // ek time pe ek hi polling
        job = viewModelScope.launch {
            delay(wait)
            while (true) {
                fetchProducts()
                delay(5_000)
            }
        }
    }

    fun stopPolling() {
        job?.cancel()
    }

    fun search(text: String) {
        query = text
        products = emptyList()
        isLoading = true
        isError = false
        startPolling(wait = 500)
    }

    private suspend fun fetchProducts() {
        try {
            products = repository.getProducts(query).products
            isError = false
            Log.d("Polling", "got ${products.size} products")
        } catch (e: CancellationException) {
            throw e // cancel ko mat rokna
        } catch (e: Exception) {
            isError = true // purana data rehne do, agli baar phir try hoga
            Log.e("Polling", "fetch failed", e)
        }
        isLoading = false
    }
}

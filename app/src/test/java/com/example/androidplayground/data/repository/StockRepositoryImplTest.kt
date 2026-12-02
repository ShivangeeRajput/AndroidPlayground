package com.example.androidplayground.data.repository

import com.example.androidplayground.data.remote.FakeStockInterceptor
import com.example.androidplayground.data.remote.RetrofitClient
import com.example.androidplayground.data.remote.StockApiService
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Test

class StockRepositoryImplTest {
    @Test
    fun `loads 50 stocks through retrofit`() = runBlocking {
        val api = RetrofitClient.create(FakeStockInterceptor(delayMillis = 0))
            .create(StockApiService::class.java)

        val stocks = StockRepositoryImpl(api).getStocks().getOrThrow()

        assertEquals(50, stocks.size)
        assertEquals("RELIANCE", stocks.first().symbol)
    }
}

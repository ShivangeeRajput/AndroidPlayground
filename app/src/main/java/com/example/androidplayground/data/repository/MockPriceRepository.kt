package com.example.androidplayground.data.repository

import com.example.androidplayground.domain.model.Stock
import com.example.androidplayground.domain.repository.PriceRepository
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import kotlin.random.Random

/** Stand-in for a live price feed: moves each price by up to 0.5% every interval. */
class MockPriceRepository(
    private val intervalMillis: Long = 1_000,
    private val random: Random = Random.Default,
) : PriceRepository {
    // Remembered so that prices do not jump back when collection restarts.
    private val latestPrices = mutableMapOf<String, Double>()

    override fun observePrices(stocks: List<Stock>): Flow<Map<String, Double>> = flow {
        var prices = stocks.associate { it.symbol to (latestPrices[it.symbol] ?: it.price) }
        while (true) {
            emit(prices)
            delay(intervalMillis)
            prices = prices.mapValues { (_, price) -> price * (1 + random.nextDouble(-0.005, 0.005)) }
            latestPrices.putAll(prices)
        }
    }
}

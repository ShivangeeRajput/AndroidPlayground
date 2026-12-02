package com.example.androidplayground.data.repository

import com.example.androidplayground.domain.model.Stock
import kotlinx.coroutines.flow.take
import kotlinx.coroutines.flow.toList
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotEquals
import org.junit.Test

class MockPriceRepositoryTest {
    @Test
    fun `emits the initial price first and then changes it`() = runTest {
        val stocks = listOf(Stock("INFY", "Infosys", 100.0))

        val emissions = MockPriceRepository().observePrices(stocks).take(2).toList()

        assertEquals(100.0, emissions[0].getValue("INFY"), 0.0)
        assertNotEquals(100.0, emissions[1].getValue("INFY"))
    }
}

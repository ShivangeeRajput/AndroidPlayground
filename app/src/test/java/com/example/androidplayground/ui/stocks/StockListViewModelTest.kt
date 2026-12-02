package com.example.androidplayground.ui.stocks

import com.example.androidplayground.domain.model.Stock
import com.example.androidplayground.domain.repository.PriceRepository
import com.example.androidplayground.domain.repository.StockRepository
import com.example.androidplayground.util.MainDispatcherRule
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.TestScope
import kotlinx.coroutines.test.UnconfinedTestDispatcher
import kotlinx.coroutines.test.advanceUntilIdle
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Assert.assertSame
import org.junit.Rule
import org.junit.Test
import java.io.IOException

@OptIn(ExperimentalCoroutinesApi::class)
class StockListViewModelTest {
    @get:Rule
    val mainDispatcherRule = MainDispatcherRule()

    private val livePrices = MutableStateFlow(emptyMap<String, Double>())

    private fun TestScope.viewModel(response: () -> List<Stock>): StockListViewModel {
        val viewModel = StockListViewModel(
            repository = object : StockRepository {
                override suspend fun getStocks() = runCatching(response)
            },
            priceRepository = object : PriceRepository {
                override fun observePrices(stocks: List<Stock>) = livePrices
            },
        )
        // livePrices only runs while it has a collector.
        backgroundScope.launch(UnconfinedTestDispatcher(testScheduler)) {
            viewModel.livePrices.collect {}
        }
        return viewModel
    }

    @Test
    fun `loading then success`() = runTest(mainDispatcherRule.dispatcher) {
        val stocks = listOf(Stock("INFY", "Infosys", 100.0))
        val viewModel = viewModel { stocks }
        assertEquals(StockListUiState.Loading, viewModel.uiState.value)
        advanceUntilIdle()
        assertEquals(StockListUiState.Success(stocks), viewModel.uiState.value)
    }

    @Test
    fun `empty list shows empty state`() = runTest(mainDispatcherRule.dispatcher) {
        val viewModel = viewModel { emptyList() }
        advanceUntilIdle()
        assertEquals(StockListUiState.Empty, viewModel.uiState.value)
    }

    @Test
    fun `failure shows error and retry recovers`() = runTest(mainDispatcherRule.dispatcher) {
        var fail = true
        val viewModel = viewModel { if (fail) throw IOException("No network") else emptyList() }
        advanceUntilIdle()
        assertEquals(StockListUiState.Error("No network"), viewModel.uiState.value)

        fail = false
        viewModel.loadStocks()
        advanceUntilIdle()
        assertEquals(StockListUiState.Empty, viewModel.uiState.value)
    }

    @Test
    fun `price ticks update alternate stocks without touching ui state`() =
        runTest(mainDispatcherRule.dispatcher) {
            val stocks = listOf("A", "B", "C", "D").map { Stock(it, it, 100.0) }
            var subscribed = emptyList<String>()
            val viewModel = StockListViewModel(
                repository = object : StockRepository {
                    override suspend fun getStocks() = Result.success(stocks)
                },
                priceRepository = object : PriceRepository {
                    override fun observePrices(stocks: List<Stock>) = livePrices
                        .also { subscribed = stocks.map { it.symbol } }
                },
            )
            backgroundScope.launch(UnconfinedTestDispatcher(testScheduler)) {
                viewModel.livePrices.collect {}
            }
            advanceUntilIdle()
            val stateBeforeTick = viewModel.uiState.value

            livePrices.value = mapOf("A" to 101.0, "C" to 99.0)
            advanceUntilIdle()

            assertEquals(listOf("A", "C"), subscribed)
            assertEquals(mapOf("A" to 101.0, "C" to 99.0), viewModel.livePrices.value)
            assertSame(stateBeforeTick, viewModel.uiState.value)
        }
}

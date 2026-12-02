package com.example.androidplayground.ui.stocks

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.androidplayground.domain.model.Stock
import com.example.androidplayground.domain.repository.PriceRepository
import com.example.androidplayground.domain.repository.StockRepository
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue

@OptIn(ExperimentalCoroutinesApi::class)
class StockListViewModel(
    private val repository: StockRepository,
    private val priceRepository: PriceRepository,
) : ViewModel() {
    private val _uiState = MutableStateFlow<StockListUiState>(StockListUiState.Loading)

    /** Changes only on load, empty or error. Price ticks never touch it. */
    val uiState: StateFlow<StockListUiState> = _uiState.asStateFlow()

    var isError by mutableStateOf(false)

    /** Latest price by symbol, for stocks at positions 1, 3, 5... only. */
    val livePrices: StateFlow<Map<String, Double>> = _uiState
        .flatMapLatest { state ->
            if (state is StockListUiState.Success) observeAlternatePrices(state.stocks)
            else flowOf(emptyMap())
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyMap())

    init {
        loadStocks()
    }

    fun loadStocks() {
        _uiState.value = StockListUiState.Loading
        viewModelScope.launch {
            repository.getStocks()
                .onSuccess { stocks ->
                    _uiState.value = if (stocks.isEmpty()) {
                        StockListUiState.Empty
                    } else {
                        StockListUiState.Success(stocks)
                    }
                }
                .onFailure { error ->
//                    _uiState.value = StockListUiState.Error(error.message ?: "Something went wrong")
                    isError = true
                }
        }
    }

    private fun observeAlternatePrices(stocks: List<Stock>): Flow<Map<String, Double>> =
        priceRepository.observePrices(stocks.filterIndexed { index, _ -> index % 2 == 0 })
}

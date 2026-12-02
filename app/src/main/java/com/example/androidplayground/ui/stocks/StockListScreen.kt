package com.example.androidplayground.ui.stocks

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.androidplayground.R
import com.example.androidplayground.core.EmptyView
import com.example.androidplayground.core.ErrorView
import com.example.androidplayground.core.LoadingView
import com.example.androidplayground.domain.model.Stock
import com.example.androidplayground.ui.stocks.components.StockList
import org.koin.androidx.compose.koinViewModel

@Composable
fun StockListScreen(
    modifier: Modifier = Modifier,
    viewModel: StockListViewModel = koinViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    // No "by" here: the value is read further down, so a tick does not recompose this screen.
    val livePrices = viewModel.livePrices.collectAsStateWithLifecycle()

    StockListContent(
        uiState = uiState,
        priceOf = { stock -> livePrices.value[stock.symbol] ?: stock.price },
        onRetry = viewModel::loadStocks,
        modifier = modifier,
        viewModel = viewModel
    )

}

@Composable
private fun StockListContent(
    uiState: StockListUiState,
    priceOf: (Stock) -> Double,
    onRetry: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: StockListViewModel,
) {
    Column(modifier.fillMaxSize()) {
        Text(
            text = stringResource(R.string.stocks_title),
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(16.dp),
        )
        when (uiState) {
            StockListUiState.Loading -> LoadingView()
            StockListUiState.Empty -> EmptyView(stringResource(R.string.stocks_empty))
            is StockListUiState.Error -> ErrorView(uiState.message, onRetry)
            is StockListUiState.Success -> Text("Something went wrong")
        }

    }

}

//@Preview(showBackground = true)
//@Composable
//private fun StockListPreview() {
//    StockListContent(
//        StockListUiState.Success(
//            listOf(
//                Stock("INFY", "Infosys", 1_520.40),
//                Stock("TCS", "Tata Consultancy Services", 3_110.75),
//            ),
//        ),
//        priceOf = { it.price },
//        onRetry = {},
//    )
//
//}

package com.example.androidplayground.data.mapper

import com.example.androidplayground.data.remote.dto.StockDto
import com.example.androidplayground.domain.model.Stock

/** Returns null for incomplete entries so that one bad item does not break the list. */
fun StockDto.toDomain(): Stock? {
    if (symbol.isNullOrBlank() || name.isNullOrBlank() || price == null) return null
    return Stock(symbol = symbol, name = name, price = price)
}

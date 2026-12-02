package com.example.androidplayground.data.remote.dto

import com.google.gson.annotations.SerializedName

/** Shape of one stock in the API response. Nullable because Gson does not enforce non-null. */
data class StockDto(
    @SerializedName("symbol") val symbol: String?,
    @SerializedName("name") val name: String?,
    @SerializedName("price") val price: Double?,
)

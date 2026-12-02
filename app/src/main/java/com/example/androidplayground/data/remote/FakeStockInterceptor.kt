package com.example.androidplayground.data.remote

import okhttp3.Interceptor
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.Protocol
import okhttp3.Response
import okhttp3.ResponseBody.Companion.toResponseBody

/**
 * Fake server: answers requests locally from resources/stocks.json, so nothing goes to the network.
 * Remove it from NetworkModule once a real backend exists.
 */
class FakeStockInterceptor(private val delayMillis: Long = 1_000) : Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        Thread.sleep(delayMillis) // Runs on an OkHttp background thread.

        val json = checkNotNull(javaClass.classLoader?.getResource("stocks.json")) {
            "stocks.json not found"
        }.readText()

        return Response.Builder()
            .request(chain.request())
            .protocol(Protocol.HTTP_1_1)
            .code(200)
            .message("OK")
            .body(json.toResponseBody("application/json".toMediaType()))
            .build()
    }
}

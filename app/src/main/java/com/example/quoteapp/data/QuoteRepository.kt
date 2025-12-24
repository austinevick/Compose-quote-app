package com.example.quoteapp.data

import android.util.Log
import com.example.quoteapp.client.httpClient
import io.ktor.client.call.body
import io.ktor.client.request.get
import kotlinx.serialization.json.Json


class QuoteRepository {

    suspend fun getRandomQuote(): QuoteModel {
        val  response = httpClient.get("https://dummyjson.com/quotes/random")
        if (response.status.value == 200) {
            val body = Json.decodeFromString<QuoteModel>(response.body())
            Log.d("QuoteRepository", "getRandomQuote: $body")
            return body
        } else {
            throw Exception("Failed to fetch random quote")
        }

    }


}
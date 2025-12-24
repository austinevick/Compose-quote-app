package com.example.quoteapp.data

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable


@Serializable
data class QuoteModel(
    @SerialName("id") val id: Int,
    @SerialName("quote") val quote: String,
    @SerialName("author") val author: String
)

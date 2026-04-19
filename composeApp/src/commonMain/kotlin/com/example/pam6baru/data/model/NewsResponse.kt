package com.example.pam6baru.data.model

import kotlinx.serialization.Serializable

@Serializable
data class NewsResponse(
    val status: String = "",
    val totalResults: Int = 0,
    val articles: List<Article> = emptyList()
)
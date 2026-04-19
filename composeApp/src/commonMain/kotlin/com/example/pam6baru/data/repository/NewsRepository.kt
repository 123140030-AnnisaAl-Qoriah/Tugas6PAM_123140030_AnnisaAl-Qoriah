package com.example.pam6baru.data.repository

import com.example.pam6baru.data.model.Article
import com.example.pam6baru.data.model.NewsResponse
import io.ktor.client.HttpClient
import io.ktor.client.call.body
import io.ktor.client.request.get

/**
 * NewsRepository abstracts the API data source from ViewModel.
 * Uses saurav.tech NewsAPI mirror (no API key required).
 *
 * Available categories: general, business, entertainment, health, science, sports, technology
 * Available country codes: in, us, gb, au, ca
 */
class NewsRepository(private val client: HttpClient) {

    private val baseUrl = "https://saurav.tech/NewsAPI"

    /**
     * Fetch top headlines by category and country.
     * Returns Result<List<Article>> – wraps both success and failure.
     */
    suspend fun getTopHeadlines(
        category: String = "general",
        country: String = "us"
    ): Result<List<Article>> {
        return try {
            val response: NewsResponse = client
                .get("$baseUrl/top-headlines/category/$category/$country.json")
                .body()
            val articles = response.articles.filter { it.title.isNotBlank() && it.title != "[Removed]" }
            Result.success(articles)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    /**
     * Fetch everything (all headlines) from a specific country.
     */
    suspend fun getEverything(country: String = "us"): Result<List<Article>> {
        return try {
            val response: NewsResponse = client
                .get("$baseUrl/everything/$country.json")
                .body()
            val articles = response.articles.filter { it.title.isNotBlank() && it.title != "[Removed]" }
            Result.success(articles)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
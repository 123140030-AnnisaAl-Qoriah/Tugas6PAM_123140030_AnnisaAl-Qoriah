package com.example.pam6baru.data.model

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class Article(
    val source: Source = Source(),
    val author: String? = null,
    val title: String = "",
    val description: String? = null,
    val url: String = "",
    @SerialName("urlToImage")
    val urlToImage: String? = null,
    @SerialName("publishedAt")
    val publishedAt: String = "",
    val content: String? = null
) {
    /** Unique stable key for LazyColumn – falls back to URL when title not unique */
    val stableId: String get() = url.ifBlank { title }

    /** Returns a clean published date string (ISO 8601 → readable) */
    val formattedDate: String
        get() {
            return try {
                // "2024-01-15T10:30:00Z" → "15 Jan 2024"
                val parts = publishedAt.split("T").firstOrNull()?.split("-") ?: return publishedAt
                if (parts.size < 3) return publishedAt
                val months = listOf(
                    "Jan", "Feb", "Mar", "Apr", "May", "Jun",
                    "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"
                )
                val monthIdx = parts[1].toIntOrNull()?.minus(1) ?: return publishedAt
                val month = months.getOrElse(monthIdx) { parts[1] }
                "${parts[2]} $month ${parts[0]}"
            } catch (e: Exception) {
                publishedAt
            }
        }
}
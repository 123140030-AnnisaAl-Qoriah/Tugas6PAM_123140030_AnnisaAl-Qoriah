package com.example.pam6baru.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pam6baru.data.model.Article
import com.example.pam6baru.data.network.HttpClientFactory
import com.example.pam6baru.data.repository.NewsRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

// ---------------------------------------------------------------------------
// UI State
// ---------------------------------------------------------------------------

sealed class NewsUiState {
    data object Loading : NewsUiState()
    data class Success(val articles: List<Article>) : NewsUiState()
    data class Error(val message: String) : NewsUiState()
}

data class NewsScreenState(
    val uiState: NewsUiState = NewsUiState.Loading,
    val selectedCategory: NewsCategory = NewsCategory.GENERAL,
    val selectedArticle: Article? = null
)

enum class NewsCategory(val label: String, val apiValue: String) {
    GENERAL("General", "general"),
    BUSINESS("Business", "business"),
    TECHNOLOGY("Tech", "technology"),
    SCIENCE("Science", "science"),
    SPORTS("Sports", "sports"),
    HEALTH("Health", "health"),
    ENTERTAINMENT("Entertainment", "entertainment")
}

// ---------------------------------------------------------------------------
// ViewModel
// ---------------------------------------------------------------------------

class NewsViewModel : ViewModel() {

    private val repository = NewsRepository(HttpClientFactory.create())

    private val _state = MutableStateFlow(NewsScreenState())
    val state: StateFlow<NewsScreenState> = _state.asStateFlow()

    init {
        loadNews()
    }

    fun loadNews() {
        viewModelScope.launch {
            _state.update { it.copy(uiState = NewsUiState.Loading) }
            val category = _state.value.selectedCategory.apiValue
            repository.getTopHeadlines(category = category)
                .onSuccess { articles ->
                    _state.update { it.copy(uiState = NewsUiState.Success(articles)) }
                }
                .onFailure { error ->
                    _state.update {
                        it.copy(
                            uiState = NewsUiState.Error(
                                error.message ?: "Failed to load news. Check your internet connection."
                            )
                        )
                    }
                }
        }
    }

    fun selectCategory(category: NewsCategory) {
        if (_state.value.selectedCategory == category) return
        _state.update { it.copy(selectedCategory = category) }
        loadNews()
    }

    fun selectArticle(article: Article) {
        _state.update { it.copy(selectedArticle = article) }
    }

    fun clearSelectedArticle() {
        _state.update { it.copy(selectedArticle = null) }
    }

    fun refresh() = loadNews()
}
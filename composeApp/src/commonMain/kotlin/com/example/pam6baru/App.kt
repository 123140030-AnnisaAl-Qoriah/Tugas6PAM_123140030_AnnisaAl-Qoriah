package com.example.pam6baru

import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.pam6baru.ui.screens.NewsDetailScreen
import com.example.pam6baru.ui.screens.NewsListScreen
import com.example.pam6baru.ui.viewmodel.NewsViewModel

/**
 * Root composable — manages navigation between List and Detail screens.
 * No NavHost needed since we only have 2 screens; back-stack handled by selectedArticle state.
 */
@Composable
fun App() {
    MaterialTheme {
        val viewModel: NewsViewModel = viewModel { NewsViewModel() }
        val state by viewModel.state.collectAsStateWithLifecycle()

        if (state.selectedArticle != null) {
            NewsDetailScreen(
                article = state.selectedArticle!!,
                onBack = { viewModel.clearSelectedArticle() }
            )
        } else {
            NewsListScreen(
                viewModel = viewModel,
                onArticleClick = { article -> viewModel.selectArticle(article) }
            )
        }
    }
}
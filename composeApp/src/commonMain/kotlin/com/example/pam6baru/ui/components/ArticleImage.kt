package com.example.pam6baru.ui.components

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

/**
 * expect declaration for image loading.
 * Default argument values HARUS dideklarasikan di sini (expect), bukan di actual.
 */
@Composable
expect fun ArticleImage(
    imageUrl: String?,
    contentDescription: String?,
    modifier: Modifier = Modifier
)
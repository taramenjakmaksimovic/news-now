package com.example.newsnow.view

import com.kwabenaberko.newsapilib.models.Article

sealed interface NewsUiState {
    object Loading : NewsUiState
    data class Success(val articles: List<Article>) : NewsUiState
    data class Error(val message: String) : NewsUiState
}

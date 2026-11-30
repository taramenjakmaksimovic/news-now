package com.example.newsnow.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.newsnow.model.NewsRepository
import com.example.newsnow.model.NewsRepositoryImpl
import com.example.newsnow.view.NewsUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

class NewsViewModel(
    private val repository: NewsRepository = NewsRepositoryImpl()
) : ViewModel() {

    private val _uiState = MutableStateFlow<NewsUiState>(NewsUiState.Loading)
    val uiState: StateFlow<NewsUiState> = _uiState.asStateFlow()

    init {
        fetchNewsTopHeadlines()
    }

    fun fetchNewsTopHeadlines(category: String = "GENERAL") {
        viewModelScope.launch {
            _uiState.value = NewsUiState.Loading
            val result = repository.getTopHeadlines(category)
            result.fold(
                onSuccess = { articles ->
                    _uiState.value = NewsUiState.Success(articles)
                },
                onFailure = { throwable ->
                    _uiState.value = NewsUiState.Error(
                        throwable.localizedMessage ?: "Failed to fetch news"
                    )
                }
            )
        }
    }

    fun fetchEverythingWithQuery(query: String) {
        viewModelScope.launch {
            _uiState.value = NewsUiState.Loading
            val result = repository.getEverything(query)
            result.fold(
                onSuccess = { articles ->
                    _uiState.value = NewsUiState.Success(articles)
                },
                onFailure = { throwable ->
                    _uiState.value = NewsUiState.Error(
                        throwable.localizedMessage ?: "Failed to search news"
                    )
                }
            )
        }
    }
}

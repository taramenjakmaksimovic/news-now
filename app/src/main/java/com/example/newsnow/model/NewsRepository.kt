package com.example.newsnow.model

import com.kwabenaberko.newsapilib.models.Article

interface NewsRepository {
    suspend fun getTopHeadlines(category: String = "GENERAL"): Result<List<Article>>
    suspend fun getEverything(query: String): Result<List<Article>>
}

package com.example.newsnow.model

import com.example.newsnow.util.Constant
import com.kwabenaberko.newsapilib.NewsApiClient
import com.kwabenaberko.newsapilib.models.Article
import com.kwabenaberko.newsapilib.models.request.EverythingRequest
import com.kwabenaberko.newsapilib.models.request.TopHeadlinesRequest
import com.kwabenaberko.newsapilib.models.response.ArticleResponse
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlin.coroutines.resume

class NewsRepositoryImpl(
    apiKey: String = Constant.apiKey
) : NewsRepository {

    private val newsApiClient = NewsApiClient(apiKey)

    override suspend fun getTopHeadlines(category: String): Result<List<Article>> {
        return suspendCancellableCoroutine { continuation ->
            val request = TopHeadlinesRequest.Builder()
                .language("en")
                .category(category)
                .build()

            newsApiClient.getTopHeadlines(request, object : NewsApiClient.ArticlesResponseCallback {
                override fun onSuccess(response: ArticleResponse?) {
                    val articles = response?.articles ?: emptyList()
                    if (continuation.isActive) {
                        continuation.resume(Result.success(articles))
                    }
                }

                override fun onFailure(throwable: Throwable?) {
                    if (continuation.isActive) {
                        val exception = throwable ?: Exception("Failed to fetch top headlines")
                        continuation.resume(Result.failure(exception))
                    }
                }
            })
        }
    }

    override suspend fun getEverything(query: String): Result<List<Article>> {
        return suspendCancellableCoroutine { continuation ->
            val request = EverythingRequest.Builder()
                .language("en")
                .q(query)
                .build()

            newsApiClient.getEverything(request, object : NewsApiClient.ArticlesResponseCallback {
                override fun onSuccess(response: ArticleResponse?) {
                    val articles = response?.articles ?: emptyList()
                    if (continuation.isActive) {
                        continuation.resume(Result.success(articles))
                    }
                }

                override fun onFailure(throwable: Throwable?) {
                    if (continuation.isActive) {
                        val exception = throwable ?: Exception("Failed to search news")
                        continuation.resume(Result.failure(exception))
                    }
                }
            })
        }
    }
}

package com.dicoding.asclepius.data

import androidx.lifecycle.LiveData
import androidx.lifecycle.liveData
import androidx.lifecycle.map
import com.dicoding.asclepius.data.local.entity.NewsEntity
import com.dicoding.asclepius.data.local.room.NewsDao
import com.dicoding.asclepius.data.remote.retrofit.ApiService
import com.dicoding.asclepius.utils.toUserFriendlyMessage

class NewsRepository private constructor(
    private val apiService: ApiService,
    private val newsDao: NewsDao,
) {

    fun getNews(): LiveData<Result<List<NewsEntity>>> = liveData {
        emit(Result.Loading)

        try {
            val response = apiService.getNews()
            val articles = response.articles

            val newsList = articles?.map { news ->
                NewsEntity(
                    news?.title ?: "",
                    news?.publishedAt,
                    news?.author,
                    news?.urlToImage,
                    news?.description,
                    news?.url,
                    news?.content,
                    news?.source?.name,
                )
            }

            newsDao.upsertNews(newsList)
        } catch (e: Exception) {
            val localData = newsDao.getNewsSync()

            if (localData.isEmpty()) {
                val errorMessage = e.toUserFriendlyMessage()

                emit(Result.Error(errorMessage))
                return@liveData
            }
        }

        val localData: LiveData<Result<List<NewsEntity>>> = newsDao.getNews().map { Result.Success(it) }
        emitSource(localData)
    }

    companion object {
        @Volatile
        private var instance: NewsRepository? = null

        fun getInstance(
            apiService: ApiService, newsDao: NewsDao
        ): NewsRepository = instance ?: synchronized(this) {
            instance ?: NewsRepository(apiService, newsDao)
        }.also { instance = it }
    }
}

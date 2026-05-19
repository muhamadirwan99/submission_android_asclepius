package com.dicoding.asclepius.di

import android.content.Context
import com.dicoding.asclepius.data.HistoryRepository
import com.dicoding.asclepius.data.NewsRepository
import com.dicoding.asclepius.data.local.room.AsclepiusDatabase
import com.dicoding.asclepius.data.remote.retrofit.ApiConfig

object Injection {
    fun provideNewsRepository(context: Context): NewsRepository {
        val apiService = ApiConfig.getApiService()
        val database = AsclepiusDatabase.getInstance(context)
        val newsDao = database.newsDao()

        return NewsRepository.getInstance(apiService, newsDao)
    }

    fun provideHistoryRepository(context: Context): HistoryRepository {
        val database = AsclepiusDatabase.getInstance(context)

        val historyDao = database.historyDao()

        return HistoryRepository.getInstance(historyDao)

    }
}
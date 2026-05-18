package com.dicoding.asclepius.ui.news

import com.dicoding.asclepius.data.Result
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.switchMap
import com.dicoding.asclepius.data.NewsRepository
import com.dicoding.asclepius.data.local.entity.NewsEntity


class NewsViewModel(private val repository: NewsRepository) : ViewModel() {

    private val _refreshTrigger = MutableLiveData<Unit>()

    val newsEvents: LiveData<Result<List<NewsEntity>>> = _refreshTrigger.switchMap {
        repository.getNews()
    }

    init {
        refresh()
    }

    fun refresh() {
        _refreshTrigger.value = Unit
    }

}
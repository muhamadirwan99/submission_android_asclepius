package com.dicoding.asclepius.ui.history

import androidx.lifecycle.ViewModel
import com.dicoding.asclepius.data.HistoryRepository

class HistoryViewModel(private val repository: HistoryRepository) : ViewModel() {
    fun getHistory() = repository.getAllHistory()
}

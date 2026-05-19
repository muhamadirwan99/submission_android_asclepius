package com.dicoding.asclepius.ui.result

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dicoding.asclepius.data.HistoryRepository
import kotlinx.coroutines.launch

class ResultViewModel(private val repository: HistoryRepository) : ViewModel() {
    fun deleteHistoryById(id: Int) {
        viewModelScope.launch {
            repository.deleteHistoryById(id)
        }
    }
}

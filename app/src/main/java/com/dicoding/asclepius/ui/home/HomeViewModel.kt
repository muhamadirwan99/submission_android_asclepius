package com.dicoding.asclepius.ui.home

import android.net.Uri
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.dicoding.asclepius.data.HistoryRepository
import com.dicoding.asclepius.data.NewsRepository
import com.dicoding.asclepius.data.local.entity.HistoryEntity
import kotlinx.coroutines.launch

class HomeViewModel(private val repository: HistoryRepository) : ViewModel() {

    var currentImageUri: Uri? = null

    fun saveHistory(imageUri: String, label: String, score: Float) {
        val history = HistoryEntity(
            imagePath = imageUri,
            label = label,
            score = score
        )
        viewModelScope.launch {
            repository.insertHistory(history)
        }
    }
}

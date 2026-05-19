package com.dicoding.asclepius.data

import androidx.lifecycle.LiveData
import com.dicoding.asclepius.data.local.entity.HistoryEntity
import com.dicoding.asclepius.data.local.room.HistoryDao

class HistoryRepository private constructor(
    private val historyDao: HistoryDao,
) {
    suspend fun insertHistory(history: HistoryEntity) {
        historyDao.insert(history)
    }

    fun getAllHistory(): LiveData<List<HistoryEntity>> {
        return historyDao.getAllHistory()
    }

    suspend fun deleteHistory(history: HistoryEntity) {
        historyDao.delete(history)
    }

    suspend fun deleteHistoryById(id: Int) {
        historyDao.deleteById(id)
    }

    companion object {
        @Volatile
        private var instance: HistoryRepository? = null

        fun getInstance(
            historyDao: HistoryDao,
        ): HistoryRepository = instance ?: synchronized(this) {
            instance ?: HistoryRepository( historyDao)
        }.also { instance = it }
    }

}
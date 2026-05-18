package com.dicoding.asclepius.data.local.room

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.dicoding.asclepius.data.local.entity.NewsEntity

@Dao
interface NewsDao {
    @Query("SELECT * FROM news_table")
    fun getNews(): LiveData<List<NewsEntity>>

    @Query("SELECT * FROM news_table")
    suspend fun getNewsSync(): List<NewsEntity>

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertEvents(events: List<NewsEntity>)

    @Query(
        """
            UPDATE news_table SET 
            title = :title, publishedAt = :publishedAt, author = :author, urlToImage = :urlToImage,
            description = :description, url = :url, content = :content, sourceName = :sourceName
            WHERE title = :title
        """
    )
    suspend fun updateNews(
        title: String,
        publishedAt: String,
        author: String?,
        urlToImage: String?,
        description: String?,
        url: String?,
        content: String?,
        sourceName: String?,
    )

    @androidx.room.Transaction
    suspend fun upsertNews(news: List<NewsEntity>?) {
        news?.let {
            insertEvents(it)
            it.forEach { event ->
                updateNews(
                    title = event.title ?: "",
                    publishedAt = event.publishedAt ?: "",
                    author = event.author,
                    urlToImage = event.urlToImage,
                    description = event.description,
                    url = event.url,
                    content = event.content,
                    sourceName = event.sourceName,
                )
            }
        }
    }
}
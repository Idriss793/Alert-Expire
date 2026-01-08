package com.example.alertexpire.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Transaction
import com.example.alertexpire.data.local.entity.Article
import com.example.alertexpire.data.local.entity.ArticleWithNotifications
import kotlinx.coroutines.flow.Flow

@Dao
interface ArticleDao {
    @Insert
    suspend fun insertArticle(article: Article): Long

    @Transaction
    @Query ("SELECT * FROM articles WHERE id = :articleId")
    suspend fun getArticleWithNotifications(articleId: Long): ArticleWithNotifications

    @Query("SELECT * FROM articles ORDER BY dateExpiration ASC")
    fun getAllArticles(): Flow<List<Article>>
}
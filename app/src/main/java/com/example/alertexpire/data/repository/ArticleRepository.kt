package com.example.alertexpire.data.repository

import com.example.alertexpire.data.local.dao.ArticleDao
import com.example.alertexpire.data.local.dao.NotificationDao
import com.example.alertexpire.data.local.entity.Article
import com.example.alertexpire.data.local.entity.NotificationEntity
import com.example.alertexpire.data.local.entity.ArticleWithNotifications
import kotlinx.coroutines.flow.Flow

class ArticleRepository(
    private val articleDao: ArticleDao,
    private val notificationDao: NotificationDao
) {

    suspend fun insertArticle(article: Article): Long {
        return articleDao.insertArticle(article)
    }

    suspend fun addNotification(notification: NotificationEntity) {
        notificationDao.insertNotification(notification)
    }

    suspend fun getArticleWithNotifications(id: Long): ArticleWithNotifications? {
        return articleDao.getArticleWithNotifications(id)
    }

     fun getAllArticles(): Flow<List<Article>> {
        return articleDao.getAllArticles()
    }
}
package com.example.alertexpire.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import com.example.alertexpire.data.local.entity.NotificationEntity

@Dao
interface NotificationDao {

    @Insert
    suspend fun insertNotification(notification: NotificationEntity)

    @Query("SELECT * FROM notifications WHERE articleId = :articleId")
    suspend fun getNotificationsForArticle(articleId: Long): List<NotificationEntity>
}
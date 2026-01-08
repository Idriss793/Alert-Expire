package com.example.alertexpire.data.local.entity

import androidx.room.Embedded
import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.Index
import androidx.room.PrimaryKey
import androidx.room.Relation


@Entity(tableName = "articles")
data class Article (
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val categorie: String,
    val type: String,
    val nom: String,
    val dateExpiration: Long,
    val imagePath: String?
)

@Entity(
    tableName = "notifications",
    foreignKeys = [
        ForeignKey(
            entity = Article::class,
            parentColumns = ["id"],
            childColumns = ["articleId"],
            onDelete = ForeignKey.CASCADE
        )
    ],
    indices = [Index("articleId")]
)
data class NotificationEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,

    val message: String,
    val timeInMillis: Long,
    val articleId: Long
)

data class ArticleWithNotifications(
    @Embedded val article: Article,

    @Relation(
        parentColumn = "id",
        entityColumn = "articleId"
    )
    val notifications: List<NotificationEntity>
)

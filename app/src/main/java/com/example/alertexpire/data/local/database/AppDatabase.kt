package com.example.alertexpire.data.local.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.alertexpire.data.local.dao.ArticleDao
import com.example.alertexpire.data.local.dao.NotificationDao
import com.example.alertexpire.data.local.entity.Article
import com.example.alertexpire.data.local.entity.NotificationEntity

@Database(
    entities = [Article::class, NotificationEntity::class],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase(){
    abstract fun articleDao(): ArticleDao
    abstract fun notificationDao(): NotificationDao

    companion object{
        private var INSTANCE: AppDatabase? = null

        fun getDatabase(context: Context): AppDatabase {
            return INSTANCE ?: synchronized(this){
                Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase:: class.java,
                    "my_db"
                ).build().also { INSTANCE = it}
            }
        }
    }
}
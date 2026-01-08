package com.example.alertexpire.ui.article

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.alertexpire.data.local.entity.Article
import androidx.lifecycle.asLiveData
import com.example.alertexpire.data.repository.ArticleRepository
import kotlinx.coroutines.launch

class ArticleViewModel(
    private val repository: ArticleRepository
) : ViewModel() {

    fun insertArticle(article: Article) = viewModelScope.launch {
        repository.insertArticle(article)
    }

    val allArticles = repository.getAllArticles().asLiveData()
}

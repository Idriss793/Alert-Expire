package com.example.alertexpire.ui.article

import android.os.Bundle
import android.view.View
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.alertexpire.R
import com.example.alertexpire.data.local.database.AppDatabase
import com.example.alertexpire.data.repository.ArticleRepository

class TousLesArticlesFragment : Fragment(R.layout.fragment_tous_les_articles) {

    private lateinit var viewModel: ArticleViewModel
    private lateinit var adapter: ArticleAdapter

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val recyclerView = view.findViewById<RecyclerView>(R.id.recyclerArticles)
        recyclerView.layoutManager = LinearLayoutManager(requireContext())

        adapter = ArticleAdapter(emptyList())
        recyclerView.adapter = adapter

        val db = AppDatabase.getDatabase(requireContext())
        val repository = ArticleRepository(
            db.articleDao(),
            db.notificationDao()
        )

        viewModel = ViewModelProvider(
            this,
            object : ViewModelProvider.Factory {
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    return ArticleViewModel(repository) as T
                }
            }
        )[ArticleViewModel::class.java]

        viewModel.allArticles.observe(viewLifecycleOwner) { articles ->
            adapter.submitList(articles)
        }
    }
}

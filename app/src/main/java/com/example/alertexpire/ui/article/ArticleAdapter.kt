package com.example.alertexpire.ui.article

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.example.alertexpire.R
import com.example.alertexpire.data.local.entity.Article
import com.example.alertexpire.util.DateUtils

class ArticleAdapter(
    private var articles: List<Article>
) : RecyclerView.Adapter<ArticleAdapter.ArticleViewHolder>() {

    class ArticleViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val nom: TextView = view.findViewById(R.id.tvNomArticle)
        val categorie: TextView = view.findViewById(R.id.tvCategorie)
        val type: TextView = view.findViewById(R.id.tvType)
        val imageView: ImageView = view.findViewById(R.id.imageArticle)
        val dateExpiration: TextView = view.findViewById(R.id.tvDateExpiration)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ArticleViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_article, parent, false)
        return ArticleViewHolder(view)
    }

    override fun onBindViewHolder(holder: ArticleViewHolder, position: Int) {
        val article = articles[position]
        holder.nom.text = article.nom
        holder.categorie.text = article.categorie
        holder.type.text = article.type
        holder.dateExpiration.text =  DateUtils.convertMillisToDate(article.dateExpiration)
        article.imagePath?.let { path ->
            holder.imageView.load(path)
        }

    }

    override fun getItemCount() = articles.size

    fun submitList(newArticles: List<Article>) {
        articles = newArticles
        notifyDataSetChanged()
    }
}

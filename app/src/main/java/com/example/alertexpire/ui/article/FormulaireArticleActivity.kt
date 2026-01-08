package com.example.alertexpire.ui.article

import android.app.Activity
import android.app.DatePickerDialog
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageButton
import android.widget.Spinner
import android.widget.Toast
import androidx.activity.result.ActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import com.example.alertexpire.R
import com.example.alertexpire.data.local.database.AppDatabase
import com.example.alertexpire.data.local.entity.Article
import com.example.alertexpire.data.repository.ArticleRepository
import com.example.alertexpire.util.DateUtils.convertDateToMillis
import com.github.dhaval2404.imagepicker.ImagePicker
import java.util.Calendar

class FormulaireArticleActivity : AppCompatActivity() {

    private lateinit var etDate : EditText
    private lateinit var imageArticle: ImageButton
    private lateinit var viewModel: ArticleViewModel
    private var imagePath: String?= null


    private val startForArticleImageResult =
        registerForActivityResult(ActivityResultContracts.StartActivityForResult()) { result ->
            val data = result.data

            when (result.resultCode) {
                Activity.RESULT_OK -> {
                    val fileUri = data?.data!!
                    imagePath = fileUri.toString()
                    imageArticle.setImageURI(fileUri)
                }
                ImagePicker.RESULT_ERROR -> {
                    Toast.makeText(this, ImagePicker.getError(data), Toast.LENGTH_SHORT).show()
                }
                else -> {
                    Toast.makeText(this, "Action annulée", Toast.LENGTH_SHORT).show()
                }
            }
        }


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        supportActionBar?.hide()
        setContentView(R.layout.activity_formulaire_article)

        val btnEnregistre: Button = findViewById(R.id.btnEnregistrer)
        etDate = findViewById(R.id.etDate)
        imageArticle = findViewById(R.id.imageArticle)

        etDate.setOnClickListener {
            val calendar = Calendar.getInstance()
            val datePicker = DatePickerDialog(
                this,
                { _, year, month, day ->
                    etDate.setText("$day/${month+1}/$year")
                },
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH)
            )
            datePicker.show()
        }



        imageArticle.setOnClickListener {
            // 2. Lancer le sélecteur (Galerie + Caméra combinées)
            ImagePicker.with(this)
                .crop()                    // Optionnel : Recadrage
                .compress(1024)            // Optionnel : Compression < 1MB
                .maxResultSize(1080, 1080) // Optionnel : Résolution max
                .createIntent { intent ->
                    startForArticleImageResult.launch(intent)
                }
        }



        //Initialisation du viewModel
        val db = AppDatabase.getDatabase(this)
        val repository = ArticleRepository(
            db.articleDao(),
            db.notificationDao()
            )

        viewModel = ViewModelProvider(
            this,
            object : ViewModelProvider.Factory {
                override fun <T : ViewModel> create(modelClass: Class<T>): T {
                    if (modelClass.isAssignableFrom(ArticleViewModel::class.java)) {
                        @Suppress("UNCHECKED_CAST")
                        return ArticleViewModel(repository) as T
                    }
                    throw IllegalArgumentException("Unknown ViewModel class")
                }
            }
        )[ArticleViewModel::class.java]

        btnEnregistre.setOnClickListener {

            val nom = findViewById<EditText>(R.id.etNomArticle).text.toString()
            val categorie = findViewById<Spinner>(R.id.spCategorie).selectedItem.toString()
            val type = findViewById<Spinner>(R.id.spType).selectedItem.toString()

            if (nom.isEmpty() || etDate.text.isNullOrEmpty()) {
                Toast.makeText(this, "Veuillez remplir tous les champs", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val dateMillis = convertDateToMillis(etDate.text.toString())

            val article = Article(
                categorie = categorie,
                type = type,
                nom = nom,
                dateExpiration = dateMillis,
                imagePath = imagePath
            )

            viewModel.insertArticle(article)

            Toast.makeText(this, "Article enregistré", Toast.LENGTH_SHORT).show()
            finish()
        }




    }
}
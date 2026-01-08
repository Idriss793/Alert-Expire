package com.example.alertexpire

import android.app.DatePickerDialog
import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.core.view.WindowInsetsControllerCompat
import androidx.viewpager2.widget.ViewPager2
import com.example.alertexpire.ui.article.FormulaireArticleActivity
import com.google.android.material.tabs.TabLayout
import com.google.android.material.tabs.TabLayoutMediator
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

class MainActivity : AppCompatActivity() {
    private lateinit var editTextDatePicker: EditText
    private lateinit var tabLayout: TabLayout
    private lateinit var viewPager: ViewPager2


    override fun onCreate(savedInstanceState: Bundle?) {
        supportActionBar?.hide()
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
        window.statusBarColor = getColor(R.color.black)
        WindowInsetsControllerCompat(window, window.decorView).isAppearanceLightStatusBars = false
        editTextDatePicker = findViewById(R.id.editText_date_picker)
        tabLayout = findViewById(R.id.tabLayout)
        viewPager = findViewById(R.id.viewPager)
        val btnAjouterArticle: Button =findViewById(R.id.AjouterArticleBtn)

        //Configuration de l'adaptateur pour le ViewPager
        viewPager.adapter = MyPagerAdapter(this)
        TabLayoutMediator(tabLayout, viewPager) { tab, position ->
            tab.text = when (position){
                0 -> "Tous les articles"
                1 -> "Expire bientôt"
                2 -> "Expire ce mois-ci"
                else -> ""
            }
        }.attach()




        val calendar = Calendar.getInstance()

        val dateSetListener = DatePickerDialog.OnDateSetListener {_, year, monthOfYaer, _ ->
            // Nous ignorons le jour du mois (_ dans le lambda)
            calendar.set(Calendar.YEAR, year)
            calendar.set(Calendar.MONTH,monthOfYaer)

            // Formatter pour afficher uniquement le mois et l'année (ex: "Février 2025")
            val dateFormat = SimpleDateFormat("MMM yyy", Locale.FRENCH)
            editTextDatePicker.setText(dateFormat.format(calendar.time))
        }

        editTextDatePicker.setOnClickListener{
            // Affiche la boîte de dialogue de sélection de date
            DatePickerDialog(
                this,
                dateSetListener,
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH)
            ).show()
        }

        btnAjouterArticle.setOnClickListener {
            val intent = Intent(this, FormulaireArticleActivity::class.java)

            startActivity(intent)
        }
    }

}
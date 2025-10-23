package com.dimsseung.myresep

import android.os.Bundle
import android.widget.TextView
import android.widget.ImageView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class DetailActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.recipe_detail)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        // Get semua elemen dari activity_detail.xml
        val tv_title = findViewById<TextView>(R.id.tv_title_detail)
        val tv_difficulty = findViewById<TextView>(R.id.tv_difficulty_detail)
        val tv_prepTime = findViewById<TextView>(R.id.tv_prepTime_detail)
        val tv_description = findViewById<TextView>(R.id.tv_description)
        val iv_poster = findViewById<ImageView>(R.id.iv_poster_detail)

        // Mengambil data dari intent dan dimasukkan ke elemen-elemen di atas
        val intent = intent
        tv_title.text = intent.getStringExtra("intent_title")
        tv_difficulty.text = intent.getStringExtra("intent_difficulty")
        val prepTimeInt = intent.getIntExtra("intent_prepTime", 0)
        tv_prepTime.text = "$prepTimeInt menit"
        tv_description.text = intent.getStringExtra("intent_description")
        iv_poster.setImageResource(intent.getIntExtra("intent_poster", 0))


    }
}
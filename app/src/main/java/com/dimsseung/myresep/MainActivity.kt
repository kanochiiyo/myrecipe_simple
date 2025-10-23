package com.dimsseung.myresep

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.appbar.MaterialToolbar

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        val toolbar = findViewById<MaterialToolbar>(R.id.materialToolbar)
        setSupportActionBar(toolbar)

        // Inisialisasi adapter dan data untuk RecyclerView
        val recipes = RecipeDataSource.getRecipes()
        val recipeAdapter = RecipeAdapter(recipes)  // membuat instance baru dari RecipeAdapter
        {
            // lambda func (merupakan param kedua dari class RecipeAdapter yang mana param kedua itu dia nerima onClickListener)
            // jadi intinya ketika ditekan, maka akan menjalankan kode di bawah ini
            // recipes mewakili objek resep tunggal yang tiap objeknya membuat detailItent yang digunakan untuk berpindah dari MainActivity ke DetailActivity.
            // 2 param (context, class tujuan)
            recipes -> val detailIntent = Intent(this, DetailActivity::class.java)

            // mengirim data resep ke DetailActivity
            detailIntent.putExtra("intent_title", recipes.title)
            detailIntent.putExtra("intent_difficulty", recipes.difficulty)
            detailIntent.putExtra("intent_prepTime", recipes.prepTime)
            detailIntent.putExtra("intent_description", recipes.description)
            detailIntent.putExtra("intent_poster", recipes.posterResource)

            // menjalankan perpindahan layar
            startActivity(detailIntent)
        }

        val recyclerView: RecyclerView = findViewById(R.id.recipe_lists)
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = recipeAdapter
    }
}
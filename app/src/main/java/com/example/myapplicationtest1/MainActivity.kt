package com.example.myapplicationtest1

import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    private val images = listOf(
        R.drawable.top,
        R.drawable.top2,
        R.drawable.top3
    )
    private var index = 0
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        val textView: TextView = findViewById(R.id.textView)
        textView.text = "Привіт, світ!"
        val button: Button = findViewById(R.id.button)
        val imageView: ImageView = findViewById(R.id.myImageView)
        val button1: Button = findViewById(R.id.button1)
        button.setOnClickListener {
            textView.text = "Текст змінено!"
            Toast.makeText(this, "Ви натиснули кнопку!", Toast.LENGTH_SHORT).show()
        }
        button1.setOnClickListener {
            index++

            if (index >= images.size) {
                index = 0
            }
            imageView.setImageResource(images[index])
            Log.d("MainActivity", "Показано фото з індексом $index")
        }
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
        Log.d("MaimActivity", "Застосунок успішно запущено!")
    }
}
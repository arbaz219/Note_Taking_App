package com.example.notetakingapp

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class NoteDetailActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_note_detail)

        val titleView = findViewById<TextView>(R.id.tvDetailTitle)
        val descView = findViewById<TextView>(R.id.tvDetailDescription)

        titleView.text = intent.getStringExtra("title")
        descView.text = intent.getStringExtra("description")
    }
}
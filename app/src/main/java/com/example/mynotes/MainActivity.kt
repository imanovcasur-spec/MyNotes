package com.example.mynotes

import android.os.Bundle
import android.view.View
import android.widget.ListView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.floatingactionbutton.FloatingActionButton

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val lvNotes = findViewById<ListView>(R.id.lvNotes)
        val tvEmpty = findViewById<TextView>(R.id.tvEmpty)
        val fabAdd = findViewById<FloatingActionButton>(R.id.fabAdd)

        // Hələlik qeyd yoxdur, boş mətn göstərilir
        lvNotes.visibility = View.GONE
        tvEmpty.visibility = View.VISIBLE

        fabAdd.setOnClickListener {
            Toast.makeText(this, "Qeyd əlavə etmə tezliklə", Toast.LENGTH_SHORT).show()
        }
    }
}
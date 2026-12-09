package com.example.mynotes

import android.content.Intent
import android.os.Bundle
import android.view.View
import android.widget.ArrayAdapter
import android.widget.ListView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.floatingactionbutton.FloatingActionButton

class MainActivity : AppCompatActivity() {

    private lateinit var lvNotes: ListView
    private lateinit var tvEmpty: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        lvNotes = findViewById(R.id.lvNotes)
        tvEmpty = findViewById(R.id.tvEmpty)
        val fabAdd = findViewById<FloatingActionButton>(R.id.fabAdd)

        fabAdd.setOnClickListener {
            startActivity(Intent(this, NoteActivity::class.java))
        }

        lvNotes.setOnItemClickListener { _, _, position, _ ->
            val intent = Intent(this, NoteActivity::class.java)
            intent.putExtra("note_index", position)
            startActivity(intent)
        }
    }

    override fun onResume() {
        super.onResume()
        refreshList()
    }

    private fun refreshList() {
        val notes = NoteStorage.loadNotes(this)

        if (notes.isEmpty()) {
            lvNotes.visibility = View.GONE
            tvEmpty.visibility = View.VISIBLE
        } else {
            lvNotes.visibility = View.VISIBLE
            tvEmpty.visibility = View.GONE
            val titles = notes.map { note ->
                if (note.title.isNotEmpty()) note.title else note.content.take(30)
            }
            lvNotes.adapter = ArrayAdapter(this, android.R.layout.simple_list_item_1, titles)
        }
    }
}
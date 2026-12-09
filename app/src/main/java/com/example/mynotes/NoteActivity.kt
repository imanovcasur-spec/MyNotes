package com.example.mynotes

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class NoteActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_note)

        val etTitle = findViewById<EditText>(R.id.etTitle)
        val etContent = findViewById<EditText>(R.id.etContent)
        val btnSave = findViewById<Button>(R.id.btnSave)
        val btnDelete = findViewById<Button>(R.id.btnDelete)

        // -1 olarsa yeni qeyddir, əks halda mövcud qeydin indeksidir
        val index = intent.getIntExtra("note_index", -1)
        val notes = NoteStorage.loadNotes(this)

        if (index >= 0 && index < notes.size) {
            etTitle.setText(notes[index].title)
            etContent.setText(notes[index].content)
        }

        btnSave.setOnClickListener {
            val title = etTitle.text.toString().trim()
            val content = etContent.text.toString().trim()

            if (title.isEmpty() && content.isEmpty()) {
                Toast.makeText(this, "Qeyd boşdur", Toast.LENGTH_SHORT).show()
            } else {
                val note = Note(title, content)
                if (index >= 0 && index < notes.size) {
                    notes[index] = note
                } else {
                    notes.add(note)
                }
                NoteStorage.saveNotes(this, notes)
                Toast.makeText(this, "Saxlandı", Toast.LENGTH_SHORT).show()
                finish()
            }
        }

        btnDelete.setOnClickListener {
            if (index >= 0 && index < notes.size) {
                notes.removeAt(index)
                NoteStorage.saveNotes(this, notes)
                Toast.makeText(this, "Silindi", Toast.LENGTH_SHORT).show()
            }
            finish()
        }
    }
}
package com.example.mynotes

import android.content.Context
import java.io.File

data class Note(val title: String, val content: String)

object NoteStorage {

    private const val FILE_NAME = "notes.txt"

    fun loadNotes(context: Context): MutableList<Note> {
        val notes = mutableListOf<Note>()
        val file = File(context.filesDir, FILE_NAME)
        if (!file.exists()) return notes

        file.readLines().forEach { line ->
            if (line.isNotBlank()) {
                val parts = line.split("|", limit = 2)
                val title = parts[0].replace("\\n", "\n")
                val content = if (parts.size > 1) parts[1].replace("\\n", "\n") else ""
                notes.add(Note(title, content))
            }
        }
        return notes
    }

    fun saveNotes(context: Context, notes: List<Note>) {
        val file = File(context.filesDir, FILE_NAME)
        val text = notes.joinToString("\n") { note ->
            note.title.replace("|", "/").replace("\n", "\\n") + "|" +
                    note.content.replace("\n", "\\n")
        }
        file.writeText(text)
    }
}
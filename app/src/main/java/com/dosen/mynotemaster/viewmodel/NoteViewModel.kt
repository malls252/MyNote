package com.dosen.mynotemaster.viewmodel

import android.app.Application
import android.content.Context
import androidx.lifecycle.AndroidViewModel
import com.dosen.mynotemaster.model.Note
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

/**
 * NoteViewModel dengan SharedPreferences untuk persistensi data.
 */
class NoteViewModel(application: Application) : AndroidViewModel(application) {

    private val sharedPreferences = application.getSharedPreferences("notes_prefs", Context.MODE_PRIVATE)
    private val gson = Gson()

    private val _notes = MutableStateFlow<List<Note>>(emptyList())
    val notes: StateFlow<List<Note>> = _notes.asStateFlow()

    private var nextId = 1L

    init {
        loadNotes()
    }

    private fun loadNotes() {
        val json = sharedPreferences.getString("notes_list", null)
        if (json != null) {
            val type = object : TypeToken<List<Note>>() {}.type
            val savedNotes: List<Note> = gson.fromJson(json, type)
            _notes.value = savedNotes
            // Update nextId agar tidak duplikat
            if (savedNotes.isNotEmpty()) {
                nextId = (savedNotes.maxOfOrNull { it.id } ?: 0L) + 1
            }
        }
    }

    private fun saveNotesToPrefs(notesList: List<Note>) {
        val json = gson.toJson(notesList)
        sharedPreferences.edit().putString("notes_list", json).apply()
    }

    fun getNoteById(id: Long): Note? =
        _notes.value.find { it.id == id }

    fun saveNote(id: Long?, content: String, color: Int, isPinned: Boolean) {
        if (content.isBlank()) return

        _notes.update { currentList ->
            val newList = if (id == null) {
                listOf(
                    Note(
                        id = nextId++,
                        content = content.trim(),
                        color = color,
                        isPinned = isPinned
                    )
                ) + currentList
            } else {
                currentList.map { note ->
                    if (note.id == id) {
                        note.copy(
                            content = content.trim(),
                            color = color,
                            isPinned = isPinned,
                            updatedAt = System.currentTimeMillis()
                        )
                    } else {
                        note
                    }
                }
            }
            val sortedList = newList.sortedWith(
                compareByDescending<Note> { it.isPinned }
                    .thenByDescending { it.updatedAt }
            )
            // Simpan ke SharedPreferences setiap ada perubahan
            saveNotesToPrefs(sortedList)
            sortedList
        }
    }

    fun deleteNote(id: Long) {
        _notes.update { currentList ->
            val newList = currentList.filterNot { it.id == id }
            saveNotesToPrefs(newList)
            newList
        }
    }
}
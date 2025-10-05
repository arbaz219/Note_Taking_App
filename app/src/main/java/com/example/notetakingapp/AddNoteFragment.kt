package com.example.notetakingapp

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.fragment.app.Fragment
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class AddNoteFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_add_note, container, false)

        val etTitle = view.findViewById<EditText>(R.id.etTitle)
        val etDescription = view.findViewById<EditText>(R.id.etDescription)
        val btnSave = view.findViewById<Button>(R.id.btnSave)

        btnSave.setOnClickListener {
            val title = etTitle.text.toString().trim()
            val desc = etDescription.text.toString().trim()

            if (title.isEmpty() || desc.isEmpty()) {
                Toast.makeText(requireContext(), "Please fill all fields", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val note = Note(title, desc)
            saveNoteToPrefs(note)

            etTitle.text.clear()
            etDescription.text.clear()
            Toast.makeText(requireContext(), "Note saved!", Toast.LENGTH_SHORT).show()
        }

        return view
    }

    private fun saveNoteToPrefs(note: Note) {
        val sharedPrefs = requireContext().getSharedPreferences("notes_prefs", Context.MODE_PRIVATE)
        val gson = Gson()

        val existingNotesJson = sharedPrefs.getString("notes_list", null)
        val type = object : TypeToken<MutableList<Note>>() {}.type
        val notesList: MutableList<Note> = if (existingNotesJson != null)
            gson.fromJson(existingNotesJson, type)
        else mutableListOf()

        notesList.add(note)
        sharedPrefs.edit().putString("notes_list", gson.toJson(notesList)).apply()
    }
}
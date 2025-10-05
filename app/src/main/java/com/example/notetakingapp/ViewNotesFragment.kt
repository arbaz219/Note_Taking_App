package com.example.notetakingapp

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

class ViewNotesFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_view_notes, container, false)
        val recyclerView = view.findViewById<RecyclerView>(R.id.recyclerView)

        recyclerView.layoutManager = LinearLayoutManager(requireContext())

        val notes = getNotesFromPrefs()
        recyclerView.adapter = NoteAdapter(notes) { note ->
            val intent = Intent(requireContext(), NoteDetailActivity::class.java)
            intent.putExtra("title", note.title)
            intent.putExtra("description", note.description)
            startActivity(intent)
        }

        return view
    }

    private fun getNotesFromPrefs(): List<Note> {
        val sharedPrefs = requireContext().getSharedPreferences("notes_prefs", Context.MODE_PRIVATE)
        val gson = Gson()
        val json = sharedPrefs.getString("notes_list", null)
        val type = object : TypeToken<List<Note>>() {}.type
        return if (json != null) gson.fromJson(json, type) else emptyList()
    }
}

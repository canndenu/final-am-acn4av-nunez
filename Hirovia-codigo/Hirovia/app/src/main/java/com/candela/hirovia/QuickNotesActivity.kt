package com.candela.hirovia

import android.app.Activity
import android.os.Bundle
import android.view.Gravity
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView

class QuickNotesActivity : Activity() {

    private lateinit var noteInput: EditText
    private lateinit var notesList: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        HiroviaUi.internalScreen(this) { content ->
            HiroviaUi.backHeader(this, content, "Desahogo · Notas rápidas", "Tu espacio libre para escribir")

            val phrase = TextView(this).apply {
                text = "Este espacio es tuyo. Escribí lo que necesités."
                gravity = Gravity.CENTER
                textSize = 15f
                setTextColor(getColor(R.color.hirovia_muted))
                background = HiroviaUi.rounded(this@QuickNotesActivity, getColor(R.color.hirovia_card_alt), 22, getColor(R.color.hirovia_border), 1)
                setPadding(dp(16), dp(16), dp(16), dp(16))
            }
            content.addView(phrase)
            noteInput = HiroviaUi.input(this, "Escribí lo que necesitás soltar, procesar o recordar...", 6)
            content.addView(noteInput)
            content.addView(HiroviaUi.softButton(this, "▣  Guardar nota") { saveNote() })
            content.addView(HiroviaUi.sectionTitle(this, "Notas guardadas"))
            notesList = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL }
            content.addView(notesList)
            renderNotes()
        }
    }

    private fun saveNote() {
        val note = noteInput.text.toString().trim()
        if (note.isEmpty()) {
            HiroviaUi.showToast(this, "Escribí una nota")
            return
        }
        HiroviaStore.quickNotes.add(0, note)
        noteInput.text.clear()
        HiroviaUi.showToast(this, "Nota guardada")
        renderNotes()
    }

    private fun renderNotes() {
        notesList.removeAllViews()
        if (HiroviaStore.quickNotes.isEmpty()) {
            notesList.addView(HiroviaUi.emptyState(this, "Todavía no guardaste notas."))
            return
        }
        HiroviaStore.quickNotes.forEach { note ->
            val card = HiroviaUi.card(this)
            card.addView(HiroviaUi.body(this, note, 15f))
            notesList.addView(card)
        }
    }
}

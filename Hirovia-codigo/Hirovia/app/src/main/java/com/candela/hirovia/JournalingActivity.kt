package com.candela.hirovia

import android.app.Activity
import android.os.Bundle
import android.view.Gravity
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView

class JournalingActivity : Activity() {

    private lateinit var feeling: EditText
    private lateinit var release: EditText
    private lateinit var gratitude: EditText
    private lateinit var priority: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        HiroviaUi.internalScreen(this) { content ->
            HiroviaUi.backHeader(this, content, "Journaling", "Reflexión diaria · guardá cómo te sentís")

            val dateCard = HiroviaUi.card(this, getColor(R.color.hirovia_card_alt), 22)
            val date = TextView(this).apply {
                text = "${HiroviaStore.todayLabel()}\nTu espacio de reflexión diaria"
                gravity = Gravity.CENTER
                textSize = 15f
                setTextColor(getColor(R.color.hirovia_muted))
            }
            dateCard.addView(date)
            content.addView(dateCard)

            content.addView(HiroviaUi.smallLabel(this, "☁  ¿Cómo me siento hoy?"))
            feeling = HiroviaUi.input(this, "Tranquila, ansiosa, esperanzada...", 2).apply { setText(HiroviaStore.journalFeeling) }
            content.addView(feeling)

            content.addView(HiroviaUi.smallLabel(this, "🌿  ¿Qué necesito soltar?"))
            release = HiroviaUi.input(this, "Algo que me pesa o me preocupa...", 2).apply { setText(HiroviaStore.journalRelease) }
            content.addView(release)

            content.addView(HiroviaUi.smallLabel(this, "🌺  Agradecimiento del día"))
            gratitude = HiroviaUi.input(this, "Hoy agradezco...", 2).apply { setText(HiroviaStore.journalGratitude) }
            content.addView(gratitude)

            content.addView(HiroviaUi.smallLabel(this, "⭐  Mi prioridad de hoy"))
            priority = HiroviaUi.input(this, "La cosa más importante que quiero lograr hoy...", 2).apply { setText(HiroviaStore.journalPriority) }
            content.addView(priority)

            content.addView(HiroviaUi.softButton(this, "▣  Guardar journaling") { saveJournal() })
        }
    }

    private fun saveJournal() {
        HiroviaStore.journalFeeling = feeling.text.toString()
        HiroviaStore.journalRelease = release.text.toString()
        HiroviaStore.journalGratitude = gratitude.text.toString()
        HiroviaStore.journalPriority = priority.text.toString()
        HiroviaUi.showToast(this, "Journaling guardado")
    }
}

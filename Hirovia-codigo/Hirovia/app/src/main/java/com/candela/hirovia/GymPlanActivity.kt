package com.candela.hirovia

import android.app.Activity
import android.graphics.Typeface
import android.os.Bundle
import android.view.ViewGroup
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView

class GymPlanActivity : Activity() {

    private lateinit var day: EditText
    private lateinit var exercise: EditText
    private lateinit var sets: EditText
    private lateinit var reps: EditText
    private lateinit var weight: EditText
    private lateinit var notes: EditText
    private lateinit var list: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        HiroviaUi.internalScreen(this) { content ->
            HiroviaUi.backHeader(this, content, "Plan semanal de Gym", "Organizá ejercicio, series, repeticiones, peso y notas")

            day = HiroviaUi.input(this, "Día: lunes, martes...")
            exercise = HiroviaUi.input(this, "Ejercicio")
            sets = HiroviaUi.input(this, "Series")
            reps = HiroviaUi.input(this, "Repeticiones")
            weight = HiroviaUi.input(this, "Peso")
            notes = HiroviaUi.input(this, "Notas", 2)

            content.addView(day)
            content.addView(exercise)
            val row = LinearLayout(this).apply { orientation = LinearLayout.HORIZONTAL }
            row.addView(sets.apply { layoutParams = LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f).apply { setMargins(0, 0, dp(6), 0) } })
            row.addView(reps.apply { layoutParams = LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f).apply { setMargins(dp(6), 0, 0, 0) } })
            content.addView(row)
            content.addView(weight)
            content.addView(notes)
            content.addView(HiroviaUi.softButton(this, "+  Guardar ejercicio") { addGymItem() })

            content.addView(HiroviaUi.sectionTitle(this, "Mi plan"))
            list = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL }
            content.addView(list)
            renderList()
        }
    }

    private fun addGymItem() {
        if (day.text.isBlank() || exercise.text.isBlank()) {
            HiroviaUi.showToast(this, "Completá día y ejercicio")
            return
        }
        HiroviaStore.gymPlan.add(
            GymPlanItem(
                day.text.toString().trim(),
                exercise.text.toString().trim(),
                sets.text.toString().trim(),
                reps.text.toString().trim(),
                weight.text.toString().trim(),
                notes.text.toString().trim()
            )
        )
        day.text.clear()
        exercise.text.clear()
        sets.text.clear()
        reps.text.clear()
        weight.text.clear()
        notes.text.clear()
        HiroviaUi.showToast(this, "Ejercicio guardado")
        renderList()
    }

    private fun renderList() {
        list.removeAllViews()
        if (HiroviaStore.gymPlan.isEmpty()) {
            list.addView(HiroviaUi.emptyState(this, "Todavía no cargaste tu plan de gym."))
            return
        }
        HiroviaStore.gymPlan.forEach { item ->
            val card = HiroviaUi.card(this)
            card.addView(TextView(this).apply {
                text = item.day
                textSize = 13f
                typeface = Typeface.DEFAULT_BOLD
                setTextColor(getColor(R.color.hirovia_primary_dark))
            })
            card.addView(TextView(this).apply {
                text = item.exercise
                textSize = 18f
                typeface = Typeface.DEFAULT_BOLD
                setTextColor(getColor(R.color.hirovia_text))
            })
            card.addView(HiroviaUi.body(this, "Series: ${item.sets.ifBlank { "-" }} · Reps: ${item.reps.ifBlank { "-" }} · Peso: ${item.weight.ifBlank { "-" }}", 14f))
            if (item.notes.isNotBlank()) card.addView(HiroviaUi.body(this, item.notes, 14f))
            list.addView(card)
        }
    }
}

package com.candela.hirovia

import android.app.Activity
import android.graphics.Typeface
import android.os.Bundle
import android.view.Gravity
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView

class HabitTrackerActivity : Activity() {

    private lateinit var table: LinearLayout
    private lateinit var progressText: TextView
    private lateinit var habitInput: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        renderScreen()
    }

    private fun renderScreen() {
        HiroviaUi.internalScreen(this) { content ->
            HiroviaUi.backHeader(this, content, "Tracker de hábitos", "Marcá tus hábitos semana a semana")

            progressText = HiroviaUi.body(this, "", 15f)
            progressText.gravity = Gravity.CENTER
            progressText.background = HiroviaUi.rounded(this, getColor(R.color.hirovia_chip), 18, getColor(R.color.hirovia_border), 1)
            progressText.setPadding(dp(14), dp(12), dp(14), dp(12))
            content.addView(progressText)

            val addRow = LinearLayout(this).apply {
                orientation = LinearLayout.HORIZONTAL
                gravity = Gravity.CENTER_VERTICAL
                setPadding(0, dp(18), 0, dp(12))
            }
            habitInput = HiroviaUi.input(this, "Nuevo hábito...").apply {
                layoutParams = LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f).apply {
                    setMargins(0, 0, dp(10), 0)
                }
            }
            addRow.addView(habitInput)
            addRow.addView(HiroviaUi.circleButton(this, "+") { addHabit() })
            content.addView(addRow)

            table = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL }
            content.addView(table)
            content.addView(HiroviaUi.softButton(this, "Guardar tracker") {
                HiroviaUi.showToast(this, "Tracker de hábitos guardado")
            })
            renderTable()
        }
    }

    private fun addHabit() {
        val habit = habitInput.text.toString().trim()
        if (habit.isEmpty()) {
            HiroviaUi.showToast(this, "Escribí un hábito")
            return
        }
        if (!HiroviaStore.habits.contains(habit)) {
            HiroviaStore.habits.add(habit)
            HiroviaStore.habitChecks[habit] = BooleanArray(7)
        }
        habitInput.text.clear()
        HiroviaUi.showToast(this, "Hábito agregado")
        renderTable()
    }

    private fun renderTable() {
        table.removeAllViews()
        table.addView(headerRow())
        HiroviaStore.habits.forEach { habit ->
            table.addView(habitRow(habit))
        }
        updateProgress()
    }

    private fun headerRow(): LinearLayout {
        val days = listOf("Hábito", "L", "M", "X", "J", "V", "S", "D")
        return LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            setPadding(dp(8), dp(8), dp(8), dp(8))
            days.forEachIndexed { index, text ->
                addView(TextView(this@HabitTrackerActivity).apply {
                    this.text = text
                    textSize = 12f
                    gravity = Gravity.CENTER
                    typeface = Typeface.DEFAULT_BOLD
                    setTextColor(getColor(R.color.hirovia_muted))
                    layoutParams = LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, if (index == 0) 1.8f else 1f)
                })
            }
        }
    }

    private fun habitRow(habit: String): LinearLayout {
        val checks = HiroviaStore.habitChecks.getOrPut(habit) { BooleanArray(7) }
        return LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
            setPadding(dp(8), dp(8), dp(8), dp(8))
            background = HiroviaUi.rounded(this@HabitTrackerActivity, getColor(R.color.hirovia_card), 18, getColor(R.color.hirovia_border), 1)
            layoutParams = LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT).apply {
                setMargins(0, 0, 0, dp(8))
            }
            addView(TextView(this@HabitTrackerActivity).apply {
                text = habit
                textSize = 14f
                setTextColor(getColor(R.color.hirovia_text))
                typeface = Typeface.DEFAULT_BOLD
                layoutParams = LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1.8f)
            })
            repeat(7) { index ->
                addView(CheckBox(this@HabitTrackerActivity).apply {
                    isChecked = checks[index]
                    gravity = Gravity.CENTER
                    setOnCheckedChangeListener { _, checked ->
                        checks[index] = checked
                        updateProgress()
                    }
                    layoutParams = LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f)
                })
            }
        }
    }

    private fun updateProgress() {
        val total = HiroviaStore.habits.size * 7
        val done = HiroviaStore.habitChecks.values.sumOf { array -> array.count { it } }
        val percent = if (total == 0) 0 else (done * 100 / total)
        progressText.text = "Progreso semanal: $done/$total casillas · $percent%"
    }
}

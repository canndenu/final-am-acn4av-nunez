package com.candela.hirovia

import android.app.Activity
import android.content.Intent
import android.graphics.Color
import android.graphics.Typeface
import android.os.Bundle
import android.view.Gravity
import android.view.ViewGroup
import android.widget.CheckBox
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView

class TasksActivity : Activity() {

    private lateinit var inputTask: EditText
    private lateinit var pendingContainer: LinearLayout
    private lateinit var completedContainer: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        renderScreen()
    }

    override fun onResume() {
        super.onResume()
        renderTaskLists()
    }

    private fun renderScreen() {
        HiroviaUi.screen(this, HiroviaUi.TAB_TASKS) { content ->
            content.addView(HiroviaUi.title(this, "Mis Tareas", 34f))
            content.addView(HiroviaUi.subtitle(this, "Todo al día 🌷"))

            val addRow = LinearLayout(this).apply {
                orientation = LinearLayout.HORIZONTAL
                gravity = Gravity.CENTER_VERTICAL
                setPadding(0, dp(8), 0, dp(14))
            }
            inputTask = HiroviaUi.input(this, "Nueva tarea...").apply {
                layoutParams = LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f).apply {
                    setMargins(0, 0, dp(10), 0)
                }
            }
            addRow.addView(inputTask)
            addRow.addView(HiroviaUi.circleButton(this, "+") { addTask() })
            content.addView(addRow)

            content.addView(HiroviaUi.sectionTitle(this, "Pendientes"))
            pendingContainer = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL }
            content.addView(pendingContainer)

            content.addView(HiroviaUi.sectionTitle(this, "Completadas"))
            completedContainer = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL }
            content.addView(completedContainer)

            addOrganizationFolder(content)
            renderTaskLists()
        }
    }

    private fun addTask() {
        val title = inputTask.text.toString().trim()
        if (title.isEmpty()) {
            HiroviaUi.showToast(this, "Escribí una tarea")
            return
        }
        HiroviaStore.tasks.add(TaskItem(title))
        inputTask.text.clear()
        HiroviaUi.showToast(this, "Tarea agregada")
        renderTaskLists()
    }

    private fun renderTaskLists() {
        if (!::pendingContainer.isInitialized || !::completedContainer.isInitialized) return

        pendingContainer.removeAllViews()
        completedContainer.removeAllViews()

        val pending = HiroviaStore.tasks.filter { !it.completed }
        val completed = HiroviaStore.tasks.filter { it.completed }

        if (pending.isEmpty()) {
            pendingContainer.addView(HiroviaUi.emptyState(this, "☑\nTodavía no agregaste tareas.\n¡Empezá por una pequeña!"))
        } else {
            pending.forEach { task -> pendingContainer.addView(taskRow(task, false)) }
        }

        if (completed.isEmpty()) {
            completedContainer.addView(HiroviaUi.emptyState(this, "Acá van a aparecer tus tareas completadas."))
        } else {
            completed.forEach { task -> completedContainer.addView(taskRow(task, true)) }
        }
    }

    private fun taskRow(task: TaskItem, completed: Boolean): LinearLayout {
        return LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
            setPadding(dp(12), dp(12), dp(12), dp(12))
            background = HiroviaUi.rounded(this@TasksActivity, getColor(R.color.hirovia_card), 22, getColor(R.color.hirovia_border), 1)
            layoutParams = LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT).apply {
                setMargins(0, 0, 0, dp(12))
            }
            val check = CheckBox(this@TasksActivity).apply {
                isChecked = completed
                setOnCheckedChangeListener { _, checked ->
                    if (checked && !task.completed) {
                        task.completed = true
                        HiroviaUi.showToast(this@TasksActivity, "Tarea completada")
                        renderTaskLists()
                    }
                }
            }
            val title = TextView(this@TasksActivity).apply {
                text = task.title
                textSize = 16f
                typeface = if (completed) Typeface.defaultFromStyle(Typeface.ITALIC) else Typeface.DEFAULT
                setTextColor(if (completed) getColor(R.color.hirovia_muted) else getColor(R.color.hirovia_text))
                layoutParams = LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f)
            }
            addView(check)
            addView(title)
        }
    }

    private fun addOrganizationFolder(content: LinearLayout) {
        val separator = TextView(this).apply {
            text = "☷  Mi carpeta de organización"
            gravity = Gravity.CENTER
            textSize = 13f
            typeface = Typeface.DEFAULT_BOLD
            setTextColor(getColor(R.color.hirovia_primary_dark))
            background = HiroviaUi.rounded(this@TasksActivity, getColor(R.color.hirovia_chip), 100, getColor(R.color.hirovia_border), 1)
            setPadding(dp(12), dp(8), dp(12), dp(8))
            layoutParams = LinearLayout.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT).apply {
                gravity = Gravity.CENTER_HORIZONTAL
                setMargins(0, dp(18), 0, dp(8))
            }
        }
        content.addView(separator)
        val hint = HiroviaUi.body(this, "Tocá una tarjeta para abrir tu herramienta", 12f)
        hint.gravity = Gravity.CENTER
        content.addView(hint)

        addToolRow(
            content,
            toolCard("♨", "Tracker de hábitos", "Marcá tus hábitos semana a semana", getColor(R.color.hirovia_pink_soft), HabitTrackerActivity::class.java),
            toolCard("✎", "Journaling", "Reflexión y bienestar emocional", getColor(R.color.hirovia_lilac_soft), JournalingActivity::class.java)
        )
        addToolRow(
            content,
            toolCard("$", "Gastos", "Registrá y totalizá tus gastos", getColor(R.color.hirovia_green_soft), ExpensesActivity::class.java),
            toolCard("☼", "Presupuesto mensual", "Planificá ingresos y ahorro", getColor(R.color.hirovia_yellow_soft), BudgetActivity::class.java)
        )
        addToolRow(
            content,
            toolCard("⚑", "Plan semanal de Gym", "Ejercicios, series y notas", getColor(R.color.hirovia_blue_soft), GymPlanActivity::class.java),
            toolCard("☁", "Desahogo / notas rápidas", "Tu espacio libre para escribir", getColor(R.color.hirovia_card_alt), QuickNotesActivity::class.java)
        )
    }

    private fun addToolRow(content: LinearLayout, left: LinearLayout, right: LinearLayout) {
        val row = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            layoutParams = LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT)
        }
        row.addView(left)
        row.addView(right)
        content.addView(row)
    }

    private fun toolCard(icon: String, title: String, description: String, color: Int, target: Class<out Activity>): LinearLayout {
        return LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(16), dp(16), dp(16), dp(14))
            background = HiroviaUi.rounded(this@TasksActivity, color, 24, getColor(R.color.hirovia_border), 1)
            isClickable = true
            setOnClickListener { startActivity(Intent(this@TasksActivity, target)) }
            layoutParams = LinearLayout.LayoutParams(0, dp(160), 1f).apply {
                setMargins(dp(5), dp(8), dp(5), dp(8))
            }
            addView(TextView(this@TasksActivity).apply {
                text = icon
                textSize = 25f
                gravity = Gravity.CENTER
                setTextColor(getColor(R.color.hirovia_primary_dark))
                background = HiroviaUi.rounded(this@TasksActivity, Color.WHITE, 100, null, 0)
                layoutParams = LinearLayout.LayoutParams(dp(44), dp(44))
            })
            addView(TextView(this@TasksActivity).apply {
                text = title
                textSize = 16f
                typeface = Typeface.DEFAULT_BOLD
                setTextColor(getColor(R.color.hirovia_text))
                setPadding(0, dp(14), 0, 0)
            })
            addView(HiroviaUi.body(this@TasksActivity, description, 12f))
            addView(TextView(this@TasksActivity).apply {
                text = "Abrir  ›"
                textSize = 12f
                typeface = Typeface.DEFAULT_BOLD
                setTextColor(getColor(R.color.hirovia_primary_dark))
                setPadding(0, dp(10), 0, 0)
            })
        }
    }
}

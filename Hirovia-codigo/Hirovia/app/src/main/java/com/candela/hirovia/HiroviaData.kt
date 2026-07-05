package com.candela.hirovia

import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

data class DailyEvent(
    val title: String,
    val time: String,
    val date: String = "",
    val color: Int = android.graphics.Color.parseColor("#BA5A5A")
)

data class DailyReminder(
    val title: String,
    var completed: Boolean = false
)

data class TaskItem(
    val title: String,
    var completed: Boolean = false
)

data class IdeaItem(
    val title: String,
    val description: String
)

data class ExpenseItem(
    val day: String,
    val reason: String,
    val amount: Double,
    val category: String
)

data class GymPlanItem(
    val day: String,
    val exercise: String,
    val sets: String,
    val reps: String,
    val weight: String,
    val notes: String
)

object HiroviaStore {
    var userName: String = "Cande"
    var userEmail: String = "admin@hirovia.com"
    var memberSince: String = "2 de julio de 2026"
    var personalPhrase: String = "Cada día es una nueva oportunidad."

    val events = mutableListOf<DailyEvent>()
    val reminders = mutableListOf<DailyReminder>()

    var waterLiters: Double = 0.0
    var steps: Int = 0
    var restHours: Double = 0.0

    val tasks = mutableListOf<TaskItem>()

    val ideas = mutableListOf<IdeaItem>()

    val habits = mutableListOf("Agua", "Gym", "Lectura", "Estudio")
    val habitChecks: MutableMap<String, BooleanArray> = mutableMapOf()

    var journalFeeling: String = ""
    var journalRelease: String = ""
    var journalGratitude: String = ""
    var journalPriority: String = ""

    val expenses = mutableListOf<ExpenseItem>()

    var budgetIncome: Double = 0.0
    var budgetFixed: Double = 0.0
    var budgetVariable: Double = 0.0
    var budgetGoal: Double = 0.0

    val gymPlan = mutableListOf<GymPlanItem>()
    val quickNotes = mutableListOf<String>()

    fun firstInitial(): String {
        return userName.trim().firstOrNull()?.uppercaseChar()?.toString() ?: "C"
    }

    fun todayLabel(): String {
        val formatter = SimpleDateFormat("EEEE, d 'de' MMMM", Locale("es", "AR"))
        return formatter.format(Calendar.getInstance().time)
    }

    fun completedTasksCount(): Int = tasks.count { it.completed }

    fun pendingTasksCount(): Int = tasks.count { !it.completed }
}

package com.candela.hirovia

import android.app.Activity
import android.app.Dialog
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.view.Gravity
import android.view.ViewGroup
import android.view.Window
import android.widget.CheckBox
import android.widget.LinearLayout
import android.widget.TextView
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

class HomeActivity : Activity() {

    private var weekOffset = 0
    private lateinit var weekLabel: TextView
    private lateinit var monthLabel: TextView
    private lateinit var weekContainer: LinearLayout
    private lateinit var eventsContainer: LinearLayout
    private lateinit var remindersContainer: LinearLayout
    private lateinit var wellnessContainer: LinearLayout

    private val eventColors = listOf(
        Color.parseColor("#A5AF79"),
        Color.parseColor("#BA5A5A"),
        Color.parseColor("#F7E49B"),
        Color.parseColor("#95CCDD"),
        Color.parseColor("#B5BAFF")
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        renderScreen()
        HiroviaUi.showToast(this, "Bienvenida ${HiroviaStore.userName}")
    }

    private fun renderScreen() {
        HiroviaUi.screen(this, HiroviaUi.TAB_HOME) { content ->

            content.setPadding(dp(24), dp(38), dp(24), dp(18))

            val topRow = LinearLayout(this).apply {
                orientation = LinearLayout.HORIZONTAL
                gravity = Gravity.CENTER_VERTICAL
                setPadding(0, dp(4), 0, dp(10))
            }

            val leftBox = LinearLayout(this).apply {
                orientation = LinearLayout.VERTICAL
                layoutParams = LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f)
            }

            leftBox.addView(HiroviaUi.title(this, "Hoy", 38f))

            val centerBox = LinearLayout(this).apply {
                orientation = LinearLayout.VERTICAL
                gravity = Gravity.CENTER
                layoutParams = LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f)
            }

            monthLabel = TextView(this).apply {
                textSize = 14f
                gravity = Gravity.CENTER
                typeface = Typeface.DEFAULT_BOLD
                setTextColor(getColor(R.color.hirovia_muted))
            }

            centerBox.addView(monthLabel)

            val calendarIcon = TextView(this).apply {
                text = "▢"
                gravity = Gravity.CENTER
                textSize = 26f
                setTextColor(getColor(R.color.hirovia_primary))
                background = HiroviaUi.rounded(
                    this@HomeActivity,
                    Color.WHITE,
                    100,
                    getColor(R.color.hirovia_border),
                    1
                )
                isClickable = true
                setOnClickListener { showCalendarDialog() }
                layoutParams = LinearLayout.LayoutParams(dp(48), dp(48))
            }

            topRow.addView(leftBox)
            topRow.addView(centerBox)
            topRow.addView(calendarIcon)
            content.addView(topRow)

            addWeekSelector(content)

            addSectionWithPlus(content, "Eventos", ::showAddEventDialog)
            eventsContainer = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL }
            content.addView(eventsContainer)

            addSectionWithPlus(content, "Lista de recordatorios", ::showAddReminderDialog)
            remindersContainer = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL }
            content.addView(remindersContainer)

            content.addView(HiroviaUi.sectionTitle(this, "Bienestar"))

            wellnessContainer = LinearLayout(this).apply {
                orientation = LinearLayout.HORIZONTAL
                gravity = Gravity.CENTER
            }

            content.addView(wellnessContainer)

            val hint = HiroviaUi.body(this, "Tocá cada tarjeta para registrar tu avance", 12f)
            hint.gravity = Gravity.CENTER
            hint.setPadding(0, dp(10), 0, dp(8))
            content.addView(hint)

            updateCalendar()
            renderEvents()
            renderReminders()
            renderWellness()
        }
    }

    private fun addWeekSelector(content: LinearLayout) {
        val selector = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
            setPadding(0, dp(10), 0, dp(8))
        }

        val prev = HiroviaUi.circleButton(this, "‹") {
            weekOffset--
            updateCalendar()
        }.apply {
            textSize = 28f
            background = HiroviaUi.rounded(
                this@HomeActivity,
                Color.WHITE,
                100,
                getColor(R.color.hirovia_border),
                1
            )
            setTextColor(getColor(R.color.hirovia_primary_dark))
        }

        weekLabel = TextView(this).apply {
            textSize = 15f
            typeface = Typeface.DEFAULT_BOLD
            gravity = Gravity.CENTER
            setTextColor(getColor(R.color.hirovia_muted))
            layoutParams = LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f)
        }

        val next = HiroviaUi.circleButton(this, "›") {
            weekOffset++
            updateCalendar()
        }.apply {
            textSize = 28f
            background = HiroviaUi.rounded(
                this@HomeActivity,
                Color.WHITE,
                100,
                getColor(R.color.hirovia_border),
                1
            )
            setTextColor(getColor(R.color.hirovia_primary_dark))
        }

        selector.addView(prev)
        selector.addView(weekLabel)
        selector.addView(next)
        content.addView(selector)

        weekContainer = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER
            setPadding(0, dp(4), 0, dp(12))
        }

        content.addView(weekContainer)
    }

    private fun addSectionWithPlus(content: LinearLayout, title: String, action: () -> Unit) {
        val row = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
            setPadding(0, dp(18), 0, dp(10))
        }

        val label = HiroviaUi.sectionTitle(this, title).apply {
            setPadding(0, 0, 0, 0)
            layoutParams = LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f)
        }

        row.addView(label)
        row.addView(HiroviaUi.circleButton(this, "+", action))
        content.addView(row)
    }

    private fun updateCalendar() {
        val monthFormatter = SimpleDateFormat("MMMM yyyy", Locale("es", "AR"))
        val today = Calendar.getInstance()
        today.add(Calendar.WEEK_OF_YEAR, weekOffset)

        monthLabel.text = monthFormatter.format(today.time).replaceFirstChar { it.uppercase() }

        weekLabel.text = when {
            weekOffset == 0 -> "Esta semana"
            weekOffset == 1 -> "Próxima semana"
            weekOffset > 1 -> "Semana +$weekOffset"
            weekOffset == -1 -> "Semana anterior"
            else -> "Semana $weekOffset"
        }

        weekContainer.removeAllViews()

        val start = Calendar.getInstance()
        start.firstDayOfWeek = Calendar.MONDAY
        start.add(Calendar.WEEK_OF_YEAR, weekOffset)

        while (start.get(Calendar.DAY_OF_WEEK) != Calendar.MONDAY) {
            start.add(Calendar.DAY_OF_MONTH, -1)
        }

        val labels = listOf("LUN", "MAR", "MIÉ", "JUE", "VIE", "SÁB", "DOM")
        val current = Calendar.getInstance()

        repeat(7) { index ->
            val day = start.clone() as Calendar
            day.add(Calendar.DAY_OF_MONTH, index)

            val selected = weekOffset == 0 &&
                    day.get(Calendar.DAY_OF_YEAR) == current.get(Calendar.DAY_OF_YEAR) &&
                    day.get(Calendar.YEAR) == current.get(Calendar.YEAR)

            val cell = LinearLayout(this).apply {
                orientation = LinearLayout.VERTICAL
                gravity = Gravity.CENTER
                setPadding(0, dp(8), 0, dp(8))
                background = if (selected) {
                    HiroviaUi.rounded(this@HomeActivity, getColor(R.color.hirovia_primary), 18, null, 0)
                } else {
                    null
                }
                layoutParams = LinearLayout.LayoutParams(0, dp(74), 1f).apply {
                    setMargins(dp(3), 0, dp(3), 0)
                }
            }

            cell.addView(TextView(this).apply {
                text = labels[index]
                gravity = Gravity.CENTER
                textSize = 11f
                typeface = Typeface.DEFAULT_BOLD
                setTextColor(if (selected) Color.WHITE else getColor(R.color.hirovia_muted))
            })

            cell.addView(TextView(this).apply {
                text = day.get(Calendar.DAY_OF_MONTH).toString()
                gravity = Gravity.CENTER
                textSize = 18f
                typeface = Typeface.DEFAULT_BOLD
                setTextColor(if (selected) Color.WHITE else getColor(R.color.hirovia_text))
                setPadding(0, dp(4), 0, 0)
            })

            weekContainer.addView(cell)
        }
    }

    private fun renderEvents() {
        eventsContainer.removeAllViews()

        if (HiroviaStore.events.isEmpty()) {
            eventsContainer.addView(HiroviaUi.emptyState(this, "▢  Sin eventos. Tocá + para agregar."))
            return
        }

        HiroviaStore.events.forEach { event ->
            val card = HiroviaUi.card(this)

            val row = LinearLayout(this).apply {
                orientation = LinearLayout.HORIZONTAL
                gravity = Gravity.CENTER_VERTICAL
            }

            val colorDot = TextView(this).apply {
                text = ""
                background = HiroviaUi.rounded(this@HomeActivity, event.color, 100, null, 0)
                layoutParams = LinearLayout.LayoutParams(dp(14), dp(14)).apply {
                    setMargins(0, 0, dp(12), 0)
                }
            }

            val textBox = LinearLayout(this).apply {
                orientation = LinearLayout.VERTICAL
                layoutParams = LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f)
            }

            textBox.addView(TextView(this).apply {
                text = event.title
                textSize = 16f
                typeface = Typeface.DEFAULT_BOLD
                setTextColor(getColor(R.color.hirovia_text))
            })

            textBox.addView(HiroviaUi.body(this, "${event.date.ifEmpty { "Hoy" }} · ${event.time}", 14f))

            row.addView(colorDot)
            row.addView(textBox)
            card.addView(row)

            eventsContainer.addView(card)
        }
    }

    private fun renderReminders() {
        remindersContainer.removeAllViews()

        val pending = HiroviaStore.reminders.filter { !it.completed }

        if (pending.isEmpty()) {
            remindersContainer.addView(HiroviaUi.emptyState(this, "☑  Sin recordatorios. Tocá + para agregar."))
            return
        }

        pending.forEach { reminder ->
            val card = LinearLayout(this).apply {
                orientation = LinearLayout.HORIZONTAL
                gravity = Gravity.CENTER_VERTICAL
                setPadding(dp(12), dp(12), dp(12), dp(12))
                background = HiroviaUi.rounded(
                    this@HomeActivity,
                    getColor(R.color.hirovia_card),
                    22,
                    getColor(R.color.hirovia_border),
                    1
                )
                layoutParams = LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    ViewGroup.LayoutParams.WRAP_CONTENT
                ).apply {
                    setMargins(0, 0, 0, dp(12))
                }
            }

            val check = CheckBox(this).apply {
                isChecked = false
                setOnCheckedChangeListener { _, checked ->
                    if (checked) {
                        reminder.completed = true
                        HiroviaUi.showToast(this@HomeActivity, "Recordatorio completado. Estás avanzando.")
                        renderReminders()
                    }
                }
            }

            val text = TextView(this).apply {
                this.text = reminder.title
                textSize = 16f
                setTextColor(getColor(R.color.hirovia_text))
                layoutParams = LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f)
            }

            card.addView(check)
            card.addView(text)
            remindersContainer.addView(card)
        }
    }

    private fun renderWellness() {
        wellnessContainer.removeAllViews()

        wellnessContainer.addView(
            wellnessCard(
                "💧",
                String.format(Locale.US, "%.1f", HiroviaStore.waterLiters),
                "litros",
                "AGUA",
                getColor(R.color.hirovia_blue_soft)
            ) {
                HiroviaStore.waterLiters += 0.5
                HiroviaUi.showToast(this, "💧 ${String.format(Locale.US, "%.2f", HiroviaStore.waterLiters)}L registrados")
                renderWellness()
            }
        )

        wellnessContainer.addView(
            wellnessCard(
                "👣",
                HiroviaStore.steps.toString(),
                "pasos",
                "PASOS",
                getColor(R.color.hirovia_green_soft)
            ) {
                HiroviaStore.steps += 1000
                HiroviaUi.showToast(this, "👣 ${HiroviaStore.steps} pasos registrados")
                renderWellness()
            }
        )

        wellnessContainer.addView(
            wellnessCard(
                "☾",
                String.format(Locale.US, "%.1f", HiroviaStore.restHours),
                "horas",
                "DESCANSO",
                getColor(R.color.hirovia_lilac_soft)
            ) {
                HiroviaStore.restHours += 0.5
                HiroviaUi.showToast(this, "☾ ${String.format(Locale.US, "%.1f", HiroviaStore.restHours)} horas registradas")
                renderWellness()
            }
        )
    }

    private fun wellnessCard(
        icon: String,
        value: String,
        unit: String,
        label: String,
        color: Int,
        action: () -> Unit
    ): LinearLayout {
        return LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            setPadding(dp(8), dp(14), dp(8), dp(14))
            background = HiroviaUi.rounded(this@HomeActivity, color, 22, getColor(R.color.hirovia_border), 1)
            isClickable = true
            setOnClickListener { action() }
            layoutParams = LinearLayout.LayoutParams(0, dp(132), 1f).apply {
                setMargins(dp(4), 0, dp(4), 0)
            }

            addView(TextView(this@HomeActivity).apply {
                text = icon
                textSize = 26f
                gravity = Gravity.CENTER
                background = HiroviaUi.rounded(this@HomeActivity, Color.WHITE, 100, null, 0)
                layoutParams = LinearLayout.LayoutParams(dp(46), dp(46))
            })

            addView(TextView(this@HomeActivity).apply {
                text = value
                textSize = 20f
                typeface = Typeface.DEFAULT_BOLD
                gravity = Gravity.CENTER
                setTextColor(getColor(R.color.hirovia_text))
                setPadding(0, dp(8), 0, 0)
            })

            addView(TextView(this@HomeActivity).apply {
                text = unit
                textSize = 12f
                gravity = Gravity.CENTER
                setTextColor(getColor(R.color.hirovia_muted))
            })

            addView(TextView(this@HomeActivity).apply {
                text = label
                textSize = 11f
                typeface = Typeface.DEFAULT_BOLD
                gravity = Gravity.CENTER
                setTextColor(getColor(R.color.hirovia_primary_dark))
                setPadding(0, dp(6), 0, 0)
            })
        }
    }

    private fun showCalendarDialog() {
        val dialog = Dialog(this)
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE)

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(18), dp(18), dp(18), dp(18))
            background = HiroviaUi.rounded(this@HomeActivity, getColor(R.color.hirovia_bg), 28, getColor(R.color.hirovia_border), 1)
        }

        val top = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
        }

        top.addView(TextView(this).apply {
            text = "Calendario"
            textSize = 26f
            typeface = Typeface.create("serif", Typeface.BOLD)
            setTextColor(getColor(R.color.hirovia_text))
            layoutParams = LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f)
        })

        top.addView(TextView(this).apply {
            text = "×"
            textSize = 24f
            gravity = Gravity.CENTER
            setTextColor(getColor(R.color.hirovia_muted))
            background = HiroviaUi.rounded(this@HomeActivity, Color.WHITE, 100, getColor(R.color.hirovia_border), 1)
            isClickable = true
            setOnClickListener { dialog.dismiss() }
            layoutParams = LinearLayout.LayoutParams(dp(42), dp(42))
        })

        root.addView(top)

        root.addView(TextView(this).apply {
            text = "Tocá un horario para marcar un evento"
            textSize = 13f
            setTextColor(getColor(R.color.hirovia_muted))
            setPadding(0, dp(4), 0, dp(14))
        })

        val daysRow = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
        }

        val days = listOf("LUN", "MAR", "MIÉ", "JUE", "VIE", "SÁB", "DOM")
        days.forEach {
            daysRow.addView(TextView(this).apply {
                text = it
                gravity = Gravity.CENTER
                textSize = 11f
                typeface = Typeface.DEFAULT_BOLD
                setTextColor(getColor(R.color.hirovia_muted))
                layoutParams = LinearLayout.LayoutParams(0, dp(32), 1f)
            })
        }

        root.addView(daysRow)

        val hours = listOf("08:00", "10:00", "12:00", "14:00", "16:00", "18:00", "20:00")

        hours.forEach { hour ->
            val row = LinearLayout(this).apply {
                orientation = LinearLayout.HORIZONTAL
            }

            days.forEach { day ->
                val slot = TextView(this).apply {
                    text = hour
                    gravity = Gravity.CENTER
                    textSize = 11f
                    setTextColor(getColor(R.color.hirovia_muted))
                    background = HiroviaUi.rounded(
                        this@HomeActivity,
                        Color.WHITE,
                        12,
                        getColor(R.color.hirovia_border),
                        1
                    )
                    isClickable = true
                    setOnClickListener {
                        dialog.dismiss()
                        showEditEventDialog("$day · $hour", hour)
                    }
                    layoutParams = LinearLayout.LayoutParams(0, dp(46), 1f).apply {
                        setMargins(dp(2), dp(2), dp(2), dp(2))
                    }
                }
                row.addView(slot)
            }

            root.addView(row)
        }

        dialog.setContentView(root)
        dialog.window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        dialog.window?.setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT)
        dialog.show()
    }

    private fun showEditEventDialog(dateLabel: String, timeValue: String) {
        val dialog = createHiroviaDialog()
        val box = dialog.findViewById<LinearLayout>(1001)

        box.addView(dialogTitle("Agregar evento"))

        val titleInput = HiroviaUi.input(this, "Add title")
        val timeInput = HiroviaUi.input(this, timeValue)
        val descriptionInput = HiroviaUi.input(this, "Add description", 3)

        var selectedColor = eventColors[1]

        box.addView(HiroviaUi.smallLabel(this, "Título"))
        box.addView(titleInput)

        box.addView(HiroviaUi.smallLabel(this, "Fecha y hora"))
        box.addView(TextView(this).apply {
            text = dateLabel
            textSize = 14f
            typeface = Typeface.DEFAULT_BOLD
            setTextColor(getColor(R.color.hirovia_text))
            setPadding(0, 0, 0, dp(8))
        })
        box.addView(timeInput)

        box.addView(HiroviaUi.smallLabel(this, "Color del evento"))

        val colorsRow = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
            setPadding(0, dp(4), 0, dp(12))
        }

        eventColors.forEach { color ->
            colorsRow.addView(TextView(this).apply {
                text = ""
                background = HiroviaUi.rounded(this@HomeActivity, color, 100, Color.WHITE, 2)
                isClickable = true
                setOnClickListener {
                    selectedColor = color
                    HiroviaUi.showToast(this@HomeActivity, "Color seleccionado")
                }
                layoutParams = LinearLayout.LayoutParams(dp(42), dp(42)).apply {
                    setMargins(dp(4), 0, dp(8), 0)
                }
            })
        }

        box.addView(colorsRow)

        box.addView(HiroviaUi.smallLabel(this, "Descripción"))
        box.addView(descriptionInput)

        box.addView(HiroviaUi.softButton(this, "Guardar evento") {
            val title = titleInput.text.toString().trim()
            val time = timeInput.text.toString().trim()

            if (title.isEmpty()) {
                HiroviaUi.showToast(this, "Agregá un título para el evento")
                return@softButton
            }

            HiroviaStore.events.add(
                DailyEvent(
                    title = title,
                    time = time.ifEmpty { timeValue },
                    date = dateLabel,
                    color = selectedColor
                )
            )

            HiroviaUi.showToast(this, "Evento guardado")
            dialog.dismiss()
            renderEvents()
        })

        dialog.show()
    }

    private fun showAddEventDialog() {
        showEditEventDialog("Hoy", "09:00 AM")
    }

    private fun showAddReminderDialog() {
        val dialog = createHiroviaDialog()
        val box = dialog.findViewById<LinearLayout>(1001)

        box.addView(dialogTitle("Nuevo recordatorio"))

        val input = HiroviaUi.input(this, "Ej. Tomar medicación, llamar a mamá...")

        box.addView(HiroviaUi.smallLabel(this, "Recordatorio"))
        box.addView(input)

        box.addView(HiroviaUi.softButton(this, "+  Agregar recordatorio") {
            val title = input.text.toString().trim()

            if (title.isEmpty()) {
                HiroviaUi.showToast(this, "Escribí un recordatorio")
                return@softButton
            }

            HiroviaStore.reminders.add(DailyReminder(title))
            HiroviaUi.showToast(this, "Recordatorio agregado")
            dialog.dismiss()
            renderReminders()
        })

        dialog.show()
    }

    private fun dialogTitle(text: String): TextView {
        return TextView(this).apply {
            this.text = text
            textSize = 20f
            typeface = Typeface.create("serif", Typeface.BOLD)
            setTextColor(getColor(R.color.hirovia_text))
            setPadding(0, 0, 0, dp(14))
        }
    }

    private fun createHiroviaDialog(): Dialog {
        val dialog = Dialog(this)
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE)

        val box = LinearLayout(this).apply {
            id = 1001
            orientation = LinearLayout.VERTICAL
            setPadding(dp(20), dp(18), dp(20), dp(20))
            background = HiroviaUi.rounded(
                this@HomeActivity,
                getColor(R.color.hirovia_bg),
                28,
                getColor(R.color.hirovia_border),
                1
            )
        }

        val wrapper = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(18), dp(18), dp(18), dp(18))
            addView(box)
        }

        dialog.setContentView(wrapper)
        dialog.window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))
        dialog.window?.setLayout(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT)

        return dialog
    }
}

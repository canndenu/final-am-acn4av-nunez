package com.candela.hirovia

import android.app.Activity
import android.os.Bundle
import android.text.InputType
import android.view.ViewGroup
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView
import java.util.Locale

class ExpensesActivity : Activity() {

    private lateinit var dayInput: EditText
    private lateinit var reasonInput: EditText
    private lateinit var amountInput: EditText
    private lateinit var categoryInput: EditText
    private lateinit var listContainer: LinearLayout
    private lateinit var totalText: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        HiroviaUi.internalScreen(this) { content ->
            HiroviaUi.backHeader(this, content, "Seguimiento de gastos", "Registrá día, motivo, cantidad y categoría")

            dayInput = HiroviaUi.input(this, "Día")
            reasonInput = HiroviaUi.input(this, "Motivo")
            amountInput = HiroviaUi.input(this, "Cantidad").apply { inputType = InputType.TYPE_CLASS_NUMBER or InputType.TYPE_NUMBER_FLAG_DECIMAL }
            categoryInput = HiroviaUi.input(this, "Categoría")
            content.addView(dayInput)
            content.addView(reasonInput)
            content.addView(amountInput)
            content.addView(categoryInput)
            content.addView(HiroviaUi.softButton(this, "+  Agregar gasto") { addExpense() })

            totalText = TextView(this).apply {
                textSize = 18f
                setTextColor(getColor(R.color.hirovia_text))
                setPadding(0, dp(22), 0, dp(10))
            }
            content.addView(totalText)
            listContainer = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL }
            content.addView(listContainer)
            renderExpenses()
        }
    }

    private fun addExpense() {
        val amount = amountInput.text.toString().replace(',', '.').toDoubleOrNull()
        if (dayInput.text.isBlank() || reasonInput.text.isBlank() || amount == null || categoryInput.text.isBlank()) {
            HiroviaUi.showToast(this, "Completá día, motivo, cantidad y categoría")
            return
        }
        HiroviaStore.expenses.add(
            ExpenseItem(
                dayInput.text.toString().trim(),
                reasonInput.text.toString().trim(),
                amount,
                categoryInput.text.toString().trim()
            )
        )
        dayInput.text.clear()
        reasonInput.text.clear()
        amountInput.text.clear()
        categoryInput.text.clear()
        HiroviaUi.showToast(this, "Gasto agregado")
        renderExpenses()
    }

    private fun renderExpenses() {
        listContainer.removeAllViews()
        val total = HiroviaStore.expenses.sumOf { it.amount }
        totalText.text = "Total gastado: $" + String.format(Locale.US, "%.2f", total)

        if (HiroviaStore.expenses.isEmpty()) {
            listContainer.addView(HiroviaUi.emptyState(this, "Todavía no registraste gastos."))
            return
        }
        HiroviaStore.expenses.forEach { expense ->
            val card = HiroviaUi.card(this)
            card.addView(TextView(this).apply {
                text = "${expense.day} · ${expense.category}"
                textSize = 13f
                setTextColor(getColor(R.color.hirovia_muted))
            })
            card.addView(TextView(this).apply {
                text = expense.reason
                textSize = 16f
                setTextColor(getColor(R.color.hirovia_text))
            })
            card.addView(TextView(this).apply {
                text = "$" + String.format(Locale.US, "%.2f", expense.amount)
                textSize = 18f
                setTextColor(getColor(R.color.hirovia_primary_dark))
            })
            listContainer.addView(card)
        }
    }
}

package com.candela.hirovia

import android.app.Activity
import android.os.Bundle
import android.text.InputType
import android.widget.EditText
import android.widget.TextView
import java.util.Locale

class BudgetActivity : Activity() {

    private lateinit var income: EditText
    private lateinit var fixed: EditText
    private lateinit var variable: EditText
    private lateinit var goal: EditText
    private lateinit var result: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        HiroviaUi.internalScreen(this) { content ->
            HiroviaUi.backHeader(this, content, "Presupuesto mensual", "Planificá ingresos, gastos y ahorro")

            content.addView(HiroviaUi.smallLabel(this, "Ingresos"))
            income = moneyInput("Ingresos del mes").apply { setText(valueText(HiroviaStore.budgetIncome)) }
            content.addView(income)

            content.addView(HiroviaUi.smallLabel(this, "Gastos fijos"))
            fixed = moneyInput("Alquiler, servicios, cuotas...").apply { setText(valueText(HiroviaStore.budgetFixed)) }
            content.addView(fixed)

            content.addView(HiroviaUi.smallLabel(this, "Gastos variables"))
            variable = moneyInput("Comida, salidas, compras...").apply { setText(valueText(HiroviaStore.budgetVariable)) }
            content.addView(variable)

            content.addView(HiroviaUi.smallLabel(this, "Ahorro objetivo"))
            goal = moneyInput("Objetivo de ahorro").apply { setText(valueText(HiroviaStore.budgetGoal)) }
            content.addView(goal)

            result = TextView(this).apply {
                textSize = 17f
                setTextColor(getColor(R.color.hirovia_text))
                background = HiroviaUi.rounded(this@BudgetActivity, getColor(R.color.hirovia_card_alt), 22, getColor(R.color.hirovia_border), 1)
                setPadding(dp(18), dp(16), dp(18), dp(16))
            }
            content.addView(result)
            content.addView(HiroviaUi.softButton(this, "Guardar presupuesto") { saveBudget() })
            updateResult()
        }
    }

    private fun moneyInput(hint: String): EditText {
        return HiroviaUi.input(this, hint).apply {
            inputType = InputType.TYPE_CLASS_NUMBER or InputType.TYPE_NUMBER_FLAG_DECIMAL
        }
    }

    private fun valueText(value: Double): String = if (value == 0.0) "" else String.format(Locale.US, "%.2f", value)

    private fun parse(input: EditText): Double = input.text.toString().replace(',', '.').toDoubleOrNull() ?: 0.0

    private fun saveBudget() {
        HiroviaStore.budgetIncome = parse(income)
        HiroviaStore.budgetFixed = parse(fixed)
        HiroviaStore.budgetVariable = parse(variable)
        HiroviaStore.budgetGoal = parse(goal)
        updateResult()
        HiroviaUi.showToast(this, "Presupuesto guardado")
    }

    private fun updateResult() {
        val monthlySaving = HiroviaStore.budgetIncome - HiroviaStore.budgetFixed - HiroviaStore.budgetVariable
        val difference = monthlySaving - HiroviaStore.budgetGoal
        val monthlySavingText = "$" + String.format(Locale.US, "%.2f", monthlySaving)
        val goalText = "$" + String.format(Locale.US, "%.2f", HiroviaStore.budgetGoal)
        val differenceText = "$" + String.format(Locale.US, "%.2f", kotlin.math.abs(difference))
        val status = if (difference >= 0) {
            "Vas $differenceText por encima del objetivo."
        } else {
            "Te faltan $differenceText para llegar al objetivo."
        }
        result.text = "Ahorro mensual estimado: $monthlySavingText\n" +
            "Objetivo: $goalText\n" +
            status
    }
}

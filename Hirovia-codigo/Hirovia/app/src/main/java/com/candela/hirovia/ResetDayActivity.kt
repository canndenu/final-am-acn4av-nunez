package com.candela.hirovia

import android.app.Activity
import android.os.Bundle
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.TextView

class ResetDayActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        HiroviaUi.internalScreen(this) { content ->
            HiroviaUi.backHeader(this, content, "Reiniciar el día", "Cuando te sentís perdida, elegí un próximo paso simple")
            val options = listOf(
                "Respirar 2 minutos",
                "Ordenar mis tareas",
                "Escribir lo que me preocupa",
                "Elegir una única prioridad",
                "Volver al inicio sin exigirme"
            )
            options.forEach { option ->
                val card = HiroviaUi.card(this)
                card.addView(TextView(this).apply {
                    text = option
                    textSize = 16f
                    setTextColor(getColor(R.color.hirovia_text))
                })
                card.isClickable = true
                card.setOnClickListener { HiroviaUi.showToast(this, "Elegiste: $option") }
                content.addView(card)
            }
        }
    }
}

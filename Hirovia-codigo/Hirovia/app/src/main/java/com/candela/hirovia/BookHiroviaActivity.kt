package com.candela.hirovia

import android.app.Activity
import android.content.Intent
import android.graphics.Color
import android.graphics.Typeface
import android.os.Bundle
import android.view.Gravity
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView

class BookHiroviaActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        HiroviaUi.internalScreen(this) { content ->
            val back = TextView(this).apply {
                text = "‹  Volver a Lecturas"
                textSize = 15f
                typeface = Typeface.DEFAULT_BOLD
                setTextColor(getColor(R.color.hirovia_primary_dark))
                setPadding(0, 0, 0, dp(16))
                isClickable = true
                setOnClickListener { finish() }
            }
            content.addView(back)

            val coverCard = HiroviaUi.card(this, getColor(R.color.hirovia_card_alt), 28)
            coverCard.gravity = Gravity.CENTER_HORIZONTAL

            coverCard.addView(TextView(this).apply {
                text = "BIBLIOTECA"
                textSize = 13f
                letterSpacing = 0.16f
                gravity = Gravity.CENTER
                typeface = Typeface.DEFAULT_BOLD
                setTextColor(getColor(R.color.hirovia_muted))
            })

            coverCard.addView(TextView(this).apply {
                text = "HIROVIA"
                textSize = 38f
                letterSpacing = 0.12f
                gravity = Gravity.CENTER
                typeface = Typeface.create("serif", Typeface.BOLD)
                setTextColor(getColor(R.color.hirovia_text))
                setPadding(0, dp(4), 0, 0)
            })

            coverCard.addView(TextView(this).apply {
                text = "El libro que te da la bienvenida a tu viaje.\nDescubrí las temporadas y empezá a caminar tu camino."
                textSize = 14f
                gravity = Gravity.CENTER
                setTextColor(getColor(R.color.hirovia_muted))
                setPadding(0, dp(6), 0, dp(16))
            })

            coverCard.addView(ImageView(this).apply {
                setImageResource(R.drawable.img_hirovia_camino)
                scaleType = ImageView.ScaleType.CENTER_CROP
                background = HiroviaUi.rounded(
                    this@BookHiroviaActivity,
                    Color.parseColor("#4B1F24"),
                    24,
                    getColor(R.color.hirovia_border),
                    1
                )
                clipToOutline = true
                layoutParams = LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    dp(250)
                )
            })

            coverCard.addView(TextView(this).apply {
                text = "EL CORAZÓN DEL PROYECTO"
                textSize = 13f
                letterSpacing = 0.12f
                gravity = Gravity.CENTER
                typeface = Typeface.DEFAULT_BOLD
                setTextColor(getColor(R.color.hirovia_muted))
                setPadding(0, dp(16), 0, 0)
            })

            coverCard.addView(TextView(this).apply {
                text = "Un viaje en seis temporadas para encontrar tu dirección."
                textSize = 15f
                gravity = Gravity.CENTER
                typeface = Typeface.create("serif", Typeface.ITALIC)
                setTextColor(getColor(R.color.hirovia_text))
                setPadding(0, dp(6), 0, 0)
            })

            content.addView(coverCard)

            content.addView(HiroviaUi.sectionTitle(this, "El mapa del viaje"))

            addIntroCard(content)

            addSeason(
                content,
                "01",
                "Temporada 1",
                "Perdida, pero en movimiento",
                "Descubrir por qué te sentís estancada, aunque tengas muchas ganas de avanzar. Tocá para leer la temporada completa."
            ) {
                val intent = Intent(this, BookSeason1Activity::class.java)

                intent.putExtra("seasonNumber", "Temporada 1")
                intent.putExtra("seasonTitle", "Perdida, pero en movimiento")
                intent.putExtra("seasonSubtitle", "Descubrí por qué te sentís estancada, aunque tengas muchas ganas de avanzar.")
                intent.putExtra("seasonKeyword", "Claridad · Enfoque · Avance · Inspiración · Bienestar")

                startActivity(intent)
            }

            addSeason(
                content,
                "02",
                "Temporada 2",
                "El ruido de las ideas",
                "Aprender a diferenciar lo importante del ruido."
            )
            addSeason(
                content,
                "03",
                "Temporada 3",
                "Construyendo mi brújula",
                "Empezar a crear una dirección propia."
            )
            addSeason(
                content,
                "04",
                "Temporada 4",
                "La acción imperfecta",
                "Dejar de esperar y empezar a construir."
            )
            addSeason(
                content,
                "05",
                "Temporada 5",
                "Más allá de la lista de tareas",
                "Descubrir que avanzar también significa cuidarte."
            )
            addSeason(
                content,
                "06",
                "Temporada 6",
                "El eco de la claridad",
                "Mirar hacia atrás, entender el camino y descubrir en quién te convertiste."
            )
        }
    }

    private fun addIntroCard(content: LinearLayout) {
        val card = HiroviaUi.card(this, Color.WHITE, 26)

        card.addView(TextView(this).apply {
            text = "La vida no cambia de un día para otro. Cambia a través de pequeñas etapas."
            textSize = 18f
            typeface = Typeface.create("serif", Typeface.BOLD)
            setTextColor(getColor(R.color.hirovia_text))
        })

        card.addView(HiroviaUi.body(
            this,
            "Este no es un libro para terminar rápido. Es un lugar al que podés volver cada vez que necesites reencontrar tu dirección.",
            14f
        ))

        content.addView(card)
    }

    private fun addSeason(
        content: LinearLayout,
        number: String,
        season: String,
        title: String,
        description: String,
        action: (() -> Unit)? = null
    ) {
        val card = HiroviaUi.card(this, getColor(R.color.hirovia_card_alt), 24)
        if (action != null) {
            card.isClickable = true
            card.setOnClickListener { action() }
        }

        val row = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
        }

        val numberBox = TextView(this).apply {
            text = number
            textSize = 17f
            typeface = Typeface.DEFAULT_BOLD
            gravity = Gravity.CENTER
            setTextColor(Color.WHITE)
            background = HiroviaUi.rounded(
                this@BookHiroviaActivity,
                getColor(R.color.hirovia_primary),
                100,
                null,
                0
            )
            layoutParams = LinearLayout.LayoutParams(dp(48), dp(48)).apply {
                setMargins(0, 0, dp(14), 0)
            }
        }

        val textBox = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            layoutParams = LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f)
        }

        textBox.addView(TextView(this).apply {
            text = season.uppercase()
            textSize = 11f
            letterSpacing = 0.08f
            typeface = Typeface.DEFAULT_BOLD
            setTextColor(getColor(R.color.hirovia_primary_dark))
        })

        textBox.addView(TextView(this).apply {
            text = title
            textSize = 19f
            typeface = Typeface.create("serif", Typeface.BOLD)
            setTextColor(getColor(R.color.hirovia_text))
            setPadding(0, dp(3), 0, 0)
        })

        textBox.addView(HiroviaUi.body(this, description, 13f))

        row.addView(numberBox)
        row.addView(textBox)
        card.addView(row)

        if (action != null) {
            card.addView(TextView(this).apply {
                text = "Leer temporada  ›"
                textSize = 13f
                typeface = Typeface.DEFAULT_BOLD
                setTextColor(getColor(R.color.hirovia_primary_dark))
                setPadding(dp(62), dp(10), 0, 0)
            })
        }

        content.addView(card)
    }
}

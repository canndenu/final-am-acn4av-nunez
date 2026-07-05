package com.candela.hirovia

import android.app.Activity
import android.graphics.Color
import android.graphics.Typeface
import android.os.Bundle
import android.view.Gravity
import android.view.ViewGroup
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.TextView

class IdeasActivity : Activity() {

    private lateinit var titleInput: EditText
    private lateinit var descriptionInput: EditText
    private lateinit var ideasContainer: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        renderScreen()
    }

    private fun renderScreen() {
        HiroviaUi.screen(this, HiroviaUi.TAB_IDEAS) { content ->

            content.setPadding(dp(24), dp(42), dp(24), dp(18))

            val title = HiroviaUi.title(this, "Mis Ideas", 34f)
            title.gravity = Gravity.CENTER
            content.addView(title)

            val subtitle = HiroviaUi.subtitle(this, "Capturá lo que pensás antes de que se vaya")
            subtitle.gravity = Gravity.CENTER
            content.addView(subtitle)

            val formCard = HiroviaUi.card(this, getColor(R.color.hirovia_card_alt), 24)

            titleInput = HiroviaUi.input(this, "Título de la idea...")
            descriptionInput = HiroviaUi.input(this, "Descripción o detalle (opcional)...", 3)

            formCard.addView(titleInput)
            formCard.addView(descriptionInput)
            formCard.addView(HiroviaUi.softButton(this, "+  Guardar idea") { saveIdea() })

            content.addView(formCard)

            val phraseCard = HiroviaUi.card(this, Color.WHITE, 26)
            phraseCard.addView(TextView(this).apply {
                text = "“Cuerpo que habita, mente que crea, alma que guía.”"
                textSize = 19f
                gravity = Gravity.CENTER
                typeface = Typeface.create("serif", Typeface.ITALIC)
                setTextColor(getColor(R.color.hirovia_text))
            })

            content.addView(phraseCard)

            content.addView(HiroviaUi.sectionTitle(this, "3 pilares de bienestar"))

            addPillarsCard(content)

            content.addView(HiroviaUi.sectionTitle(this, "Carpetas de inspiración"))

            addFolder(
                content,
                icon = "♡",
                title = "Cuerpo",
                description = "Rutinas, cuidado, movimiento y recetas simples.",
                color = Color.parseColor("#F8D7E6"),
                ideas = listOf(
                    "Rutina de skincare de mañana",
                    "Rutina de skincare de noche",
                    "Checklist para tomar más agua",
                    "Rutina de piernas y glúteos",
                    "Rutina rápida de abdomen",
                    "Caminata suave de 20 minutos",
                    "Receta proteica dulce",
                    "Desayuno fácil con proteína",
                    "Snack saludable para merienda",
                    "Ideas de comidas simples para la semana"
                )
            )

            addFolder(
                content,
                icon = "✦",
                title = "Mente",
                description = "Ideas para crear, escribir, leer y ordenar pensamientos.",
                color = Color.parseColor("#E8DDFB"),
                ideas = listOf(
                    "Idea para dibujar: tu lugar seguro",
                    "Idea para escribir: carta a tu yo futuro",
                    "Lista de libros cortos gratuitos",
                    "Afirmación: puedo avanzar de a poco",
                    "Afirmación: no necesito hacerlo perfecto",
                    "Escribir 5 ideas sin juzgarlas",
                    "Leer 10 minutos sin distracciones",
                    "Ordenar pendientes en 3 prioridades",
                    "Crear un mini tablero de visión",
                    "Anotar una idea de proyecto"
                )
            )

            addFolder(
                content,
                icon = "☾",
                title = "Alma",
                description = "Calma, música, meditación y conexión interior.",
                color = Color.parseColor("#FFF0B8"),
                ideas = listOf(
                    "Playlist relajante para estudiar",
                    "Playlist suave para ordenar tu cuarto",
                    "Meditación de 5 minutos",
                    "Respiración para bajar ansiedad",
                    "Escribir lo que necesitás soltar",
                    "Ritual simple para cerrar el día",
                    "Frase para volver a empezar",
                    "Momento sin celular por 15 minutos",
                    "Agradecer tres cosas del día",
                    "Crear una lista de canciones que te calmen"
                )
            )

            ideasContainer = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL }
            content.addView(HiroviaUi.sectionTitle(this, "Ideas guardadas"))
            content.addView(ideasContainer)

            renderIdeas()
        }
    }

    private fun addPillarsCard(content: LinearLayout) {
        val card = HiroviaUi.card(this, Color.WHITE, 28)

        val row = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER
        }

        row.addView(pillarCircle("CUERPO", "Tu cuerpo es tu templo,\ncuidalo porque es el\núnico lugar que tenés\npara vivir."))
        row.addView(pillarCircle("MENTE", "La mente lo es todo.\nEn lo que pensás,\nte convertís."))
        row.addView(pillarCircle("ALMA", "Nutre tu alma con amor,\ngratitud y pensamientos\npositivos."))

        card.addView(row)
        content.addView(card)
    }

    private fun pillarCircle(title: String, text: String): LinearLayout {
        return LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            background = HiroviaUi.rounded(
                this@IdeasActivity,
                getColor(R.color.hirovia_bg),
                100,
                getColor(R.color.hirovia_border),
                1
            )
            setPadding(dp(8), dp(8), dp(8), dp(8))
            layoutParams = LinearLayout.LayoutParams(0, dp(118), 1f).apply {
                setMargins(dp(3), 0, dp(3), 0)
            }

            addView(TextView(this@IdeasActivity).apply {
                this.text = title
                textSize = 11f
                gravity = Gravity.CENTER
                typeface = Typeface.DEFAULT_BOLD
                setTextColor(getColor(R.color.hirovia_text))
            })

            addView(TextView(this@IdeasActivity).apply {
                this.text = text
                textSize = 9f
                gravity = Gravity.CENTER
                setTextColor(getColor(R.color.hirovia_muted))
                setPadding(0, dp(4), 0, 0)
            })
        }
    }

    private fun addFolder(
        content: LinearLayout,
        icon: String,
        title: String,
        description: String,
        color: Int,
        ideas: List<String>
    ) {
        val folder = HiroviaUi.card(this, color, 26)

        folder.addView(TextView(this).apply {
            text = "$icon  $title"
            textSize = 22f
            typeface = Typeface.create("serif", Typeface.BOLD)
            setTextColor(getColor(R.color.hirovia_text))
        })

        folder.addView(TextView(this).apply {
            text = description
            textSize = 13f
            setTextColor(getColor(R.color.hirovia_muted))
            setPadding(0, dp(4), 0, dp(12))
        })

        val grid = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
        }

        ideas.chunked(2).forEach { pair ->
            val row = LinearLayout(this).apply {
                orientation = LinearLayout.HORIZONTAL
            }

            pair.forEach { idea ->
                row.addView(inspirationCard(idea))
            }

            if (pair.size == 1) {
                row.addView(LinearLayout(this).apply {
                    layoutParams = LinearLayout.LayoutParams(0, 1, 1f)
                })
            }

            grid.addView(row)
        }

        folder.addView(grid)
        content.addView(folder)
    }

    private fun inspirationCard(text: String): TextView {
        return TextView(this).apply {
            this.text = text
            textSize = 12f
            setTextColor(getColor(R.color.hirovia_text))
            setPadding(dp(12), dp(12), dp(12), dp(12))
            background = HiroviaUi.rounded(
                this@IdeasActivity,
                Color.WHITE,
                18,
                getColor(R.color.hirovia_border),
                1
            )
            layoutParams = LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f).apply {
                setMargins(dp(4), dp(4), dp(4), dp(4))
            }
        }
    }

    private fun saveIdea() {
        val title = titleInput.text.toString().trim()
        val description = descriptionInput.text.toString().trim()

        if (title.isEmpty()) {
            HiroviaUi.showToast(this, "Escribí un título para la idea")
            return
        }

        HiroviaStore.ideas.add(
            0,
            IdeaItem(
                title,
                description.ifEmpty { "Idea guardada en tu espacio creativo." }
            )
        )

        titleInput.text.clear()
        descriptionInput.text.clear()

        HiroviaUi.showToast(this, "Idea guardada")
        renderIdeas()
    }

    private fun renderIdeas() {
        ideasContainer.removeAllViews()

        if (HiroviaStore.ideas.isEmpty()) {
            ideasContainer.addView(
                HiroviaUi.emptyState(
                    this,
                    "♢\nAcá van a vivir tus ideas personales.\n¡Guardá la primera!"
                )
            )
            return
        }

        HiroviaStore.ideas.forEach { idea ->
            val card = HiroviaUi.card(this)

            card.addView(TextView(this).apply {
                text = idea.title
                textSize = 18f
                typeface = Typeface.DEFAULT_BOLD
                setTextColor(getColor(R.color.hirovia_text))
            })

            card.addView(HiroviaUi.body(this, idea.description, 14f))

            ideasContainer.addView(card)
        }
    }
}

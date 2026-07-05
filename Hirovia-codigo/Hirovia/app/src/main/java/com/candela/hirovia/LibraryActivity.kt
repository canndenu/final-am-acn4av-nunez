package com.candela.hirovia

import android.app.Activity
import android.content.Intent
import android.graphics.Typeface
import android.os.Bundle
import android.view.Gravity
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView

class LibraryActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        HiroviaUi.screen(this, HiroviaUi.TAB_LIBRARY) { content ->
            content.addView(HiroviaUi.title(this, "Lecturas", 34f))
            content.addView(HiroviaUi.subtitle(this, "Pequeñas dosis de claridad e inspiración"))

            content.addView(
                bookFolderCard(
                    title = "Libro de Hirovia",
                    subtitle = "Temporadas y episodios",
                    actionText = "Entrar al universo Hirovia"
                ) {
                    startActivity(Intent(this, BookHiroviaActivity::class.java))
                }
            )

            content.addView(
                folderCard(
                    title = "Frases y videos motivadores",
                    subtitle = "Inspiración para volver a empezar",
                    actionText = "Abrir carpeta",
                    color = getColor(R.color.hirovia_pink_soft)
                ) {
                    HiroviaUi.showToast(this, "Próximamente: frases y videos")
                }
            )

            content.addView(HiroviaUi.sectionTitle(this, "Lecturas breves"))
            addReading(
                content,
                "Volver a empezar también es avanzar",
                "Motivación",
                "Una lectura para esos días donde necesitás recordar que seguir cuenta."
            )
            addReading(
                content,
                "No necesitás hacerlo todo hoy",
                "Bienestar",
                "Una pausa para bajar la exigencia y elegir un próximo paso."
            )
            addReading(
                content,
                "Elegir una prioridad puede cambiar tu día",
                "Organización",
                "Una guía simple para volver al foco sin abrumarte."
            )
        }
    }

    private fun bookFolderCard(
        title: String,
        subtitle: String,
        actionText: String,
        action: () -> Unit
    ): LinearLayout {
        return LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(18), dp(18), dp(18), dp(18))
            background = HiroviaUi.rounded(
                this@LibraryActivity,
                getColor(R.color.hirovia_lilac_soft),
                24,
                getColor(R.color.hirovia_border),
                1
            )
            isClickable = true
            setOnClickListener { action() }
            layoutParams = LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            ).apply {
                setMargins(0, dp(8), 0, dp(14))
            }

            addView(ImageView(this@LibraryActivity).apply {
                setImageResource(R.drawable.img_hirovia_camino)
                scaleType = ImageView.ScaleType.CENTER_CROP
                background = HiroviaUi.rounded(
                    this@LibraryActivity,
                    getColor(R.color.hirovia_card_alt),
                    18,
                    getColor(R.color.hirovia_border),
                    1
                )
                clipToOutline = true
                layoutParams = LinearLayout.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    dp(150)
                ).apply {
                    setMargins(0, 0, 0, dp(14))
                }
            })

            addView(TextView(this@LibraryActivity).apply {
                text = title
                textSize = 22f
                typeface = Typeface.create("serif", Typeface.BOLD)
                setTextColor(getColor(R.color.hirovia_text))
            })

            addView(HiroviaUi.body(this@LibraryActivity, subtitle, 14f))

            addView(TextView(this@LibraryActivity).apply {
                text = "$actionText  ›"
                textSize = 13f
                typeface = Typeface.DEFAULT_BOLD
                setTextColor(getColor(R.color.hirovia_primary_dark))
                setPadding(0, dp(12), 0, 0)
            })
        }
    }

    private fun folderCard(
        title: String,
        subtitle: String,
        actionText: String,
        color: Int,
        action: () -> Unit
    ): LinearLayout {
        return LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(18), dp(18), dp(18), dp(18))
            background = HiroviaUi.rounded(this@LibraryActivity, color, 24, getColor(R.color.hirovia_border), 1)
            isClickable = true
            setOnClickListener { action() }
            layoutParams = LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            ).apply {
                setMargins(0, dp(8), 0, dp(14))
            }

            addView(TextView(this@LibraryActivity).apply {
                text = "□"
                textSize = 28f
                gravity = Gravity.CENTER
                setTextColor(getColor(R.color.hirovia_primary_dark))
                background = HiroviaUi.rounded(this@LibraryActivity, getColor(R.color.white), 100, null, 0)
                layoutParams = LinearLayout.LayoutParams(dp(50), dp(50))
            })

            addView(TextView(this@LibraryActivity).apply {
                text = title
                textSize = 20f
                typeface = Typeface.create("serif", Typeface.BOLD)
                setTextColor(getColor(R.color.hirovia_text))
                setPadding(0, dp(14), 0, 0)
            })

            addView(HiroviaUi.body(this@LibraryActivity, subtitle, 14f))

            addView(TextView(this@LibraryActivity).apply {
                text = "$actionText  ›"
                textSize = 13f
                typeface = Typeface.DEFAULT_BOLD
                setTextColor(getColor(R.color.hirovia_primary_dark))
                setPadding(0, dp(12), 0, 0)
            })
        }
    }

    private fun addReading(content: LinearLayout, title: String, tag: String, description: String) {
        val card = HiroviaUi.card(this, getColor(R.color.hirovia_card_alt), 24)

        card.addView(TextView(this).apply {
            text = tag.uppercase()
            textSize = 11f
            letterSpacing = 0.08f
            typeface = Typeface.DEFAULT_BOLD
            gravity = Gravity.END
            setTextColor(getColor(R.color.hirovia_primary_dark))
        })

        card.addView(TextView(this).apply {
            text = title
            textSize = 20f
            typeface = Typeface.create("serif", Typeface.BOLD)
            setTextColor(getColor(R.color.hirovia_text))
            setPadding(0, dp(12), 0, 0)
        })

        card.addView(HiroviaUi.body(this, description, 14f))

        card.addView(TextView(this).apply {
            text = "Leer más  ›"
            textSize = 13f
            typeface = Typeface.DEFAULT_BOLD
            setTextColor(getColor(R.color.hirovia_primary_dark))
            setPadding(0, dp(12), 0, 0)
        })

        content.addView(card)
    }
}

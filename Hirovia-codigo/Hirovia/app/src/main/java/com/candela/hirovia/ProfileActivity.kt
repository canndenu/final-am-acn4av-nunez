package com.candela.hirovia

import android.app.Activity
import android.content.Intent
import android.graphics.Color
import android.graphics.Typeface
import android.os.Bundle
import android.view.Gravity
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.TextView

class ProfileActivity : Activity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        renderScreen()
    }

    override fun onResume() {
        super.onResume()
        renderScreen()
    }

    private fun renderScreen() {
        HiroviaUi.screen(this, HiroviaUi.TAB_PROFILE) { content ->

            content.setPadding(dp(22), dp(42), dp(22), dp(22))

            val avatarRow = LinearLayout(this).apply {
                orientation = LinearLayout.HORIZONTAL
                gravity = Gravity.CENTER_VERTICAL
                setPadding(0, 0, 0, dp(18))
            }

            val textBox = LinearLayout(this).apply {
                orientation = LinearLayout.VERTICAL
                layoutParams = LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f)
            }

            textBox.addView(TextView(this).apply {
                text = "Mi espacio personal"
                textSize = 13f
                setTextColor(getColor(R.color.hirovia_muted))
                setPadding(0, 0, 0, dp(4))
            })

            textBox.addView(TextView(this).apply {
                text = "Buenos días,\n${HiroviaStore.userName} 🩷"
                textSize = 30f
                typeface = Typeface.create("serif", Typeface.BOLD)
                setTextColor(getColor(R.color.hirovia_text))
                includeFontPadding = true
            })

            val avatar = TextView(this).apply {
                text = HiroviaStore.firstInitial()
                textSize = 18f
                gravity = Gravity.CENTER
                typeface = Typeface.DEFAULT_BOLD
                setTextColor(Color.WHITE)
                background = HiroviaUi.gradient(
                    this@ProfileActivity,
                    getColor(R.color.hirovia_primary),
                    getColor(R.color.hirovia_lilac),
                    22
                )
                layoutParams = LinearLayout.LayoutParams(dp(58), dp(58))
            }

            avatarRow.addView(textBox)
            avatarRow.addView(avatar)
            content.addView(avatarRow)

            val phraseCard = HiroviaUi.card(this, getColor(R.color.hirovia_primary), 24)
            phraseCard.background = HiroviaUi.gradient(
                this,
                getColor(R.color.hirovia_primary),
                getColor(R.color.hirovia_lilac),
                24
            )

            phraseCard.addView(TextView(this).apply {
                text = "✧  FRASE DEL DÍA"
                textSize = 12f
                letterSpacing = 0.1f
                typeface = Typeface.DEFAULT_BOLD
                setTextColor(Color.WHITE)
            })

            phraseCard.addView(TextView(this).apply {
                text = "\"Cada idea guardada es una semilla plantada.\""
                textSize = 18f
                typeface = Typeface.create("serif", Typeface.ITALIC)
                setTextColor(Color.WHITE)
                setPadding(0, dp(10), 0, 0)
            })

            content.addView(phraseCard)

            val summary = HiroviaUi.card(this, getColor(R.color.hirovia_card_alt), 22)

            summary.addView(TextView(this).apply {
                text = "♡  RESUMEN DE HOY"
                textSize = 12f
                letterSpacing = 0.08f
                typeface = Typeface.DEFAULT_BOLD
                setTextColor(getColor(R.color.hirovia_muted))
            })

            summary.addView(TextView(this).apply {
                text = "☕  ¡Sin tareas pendientes! Disfrutá tu día."
                textSize = 16f
                typeface = Typeface.DEFAULT_BOLD
                setTextColor(getColor(R.color.hirovia_text))
                setPadding(0, dp(8), 0, 0)
            })

            content.addView(summary)

            val section = HiroviaUi.sectionTitle(this, "Accesos rápidos")
            section.setPadding(0, dp(28), 0, dp(12))
            content.addView(section)

            addQuickAccessGrid(content)

            addEditProfileButton(content)
        }
    }

    private fun addQuickAccessGrid(content: LinearLayout) {
        val row1 = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
        }

        val row2 = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
        }

        row1.addView(
            accessCard("☑", "Mis tareas", "${HiroviaStore.pendingTasksCount()} pendientes") {
                startActivity(Intent(this, TasksActivity::class.java))
            }
        )

        row1.addView(
            accessCard("♢", "Ideas", "Espacio creativo") {
                startActivity(Intent(this, IdeasActivity::class.java))
            }
        )

        row2.addView(
            accessCard("□", "Lecturas", "Inspiración breve") {
                startActivity(Intent(this, LibraryActivity::class.java))
            }
        )

        row2.addView(
            accessCard("▢", "Mi agenda", "Calendario del día") {
                startActivity(Intent(this, HomeActivity::class.java))
            }
        )

        content.addView(row1)
        content.addView(row2)
    }

    private fun accessCard(
        icon: String,
        title: String,
        detail: String,
        action: () -> Unit
    ): LinearLayout {
        return LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(14), dp(14), dp(14), dp(14))
            background = HiroviaUi.rounded(
                this@ProfileActivity,
                getColor(R.color.hirovia_card_alt),
                22,
                getColor(R.color.hirovia_border),
                1
            )
            isClickable = true
            setOnClickListener { action() }

            layoutParams = LinearLayout.LayoutParams(0, dp(132), 1f).apply {
                setMargins(dp(4), 0, dp(4), dp(12))
            }

            addView(TextView(this@ProfileActivity).apply {
                text = icon
                textSize = 22f
                gravity = Gravity.CENTER
                setTextColor(getColor(R.color.hirovia_primary))
                background = HiroviaUi.rounded(this@ProfileActivity, Color.WHITE, 100, null, 0)
                layoutParams = LinearLayout.LayoutParams(dp(42), dp(42))
            })

            addView(TextView(this@ProfileActivity).apply {
                text = title
                textSize = 15f
                typeface = Typeface.DEFAULT_BOLD
                setTextColor(getColor(R.color.hirovia_text))
                setPadding(0, dp(10), 0, 0)
                maxLines = 2
            })

            addView(TextView(this@ProfileActivity).apply {
                text = detail
                textSize = 12f
                setTextColor(getColor(R.color.hirovia_muted))
                setPadding(0, dp(4), 0, 0)
                maxLines = 2
            })
        }
    }

    private fun addEditProfileButton(content: LinearLayout) {
        val edit = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
            setPadding(dp(16), dp(14), dp(16), dp(14))
            background = HiroviaUi.rounded(
                this@ProfileActivity,
                getColor(R.color.hirovia_card_alt),
                22,
                getColor(R.color.hirovia_border),
                1
            )
            isClickable = true
            setOnClickListener {
                startActivity(Intent(this@ProfileActivity, EditProfileActivity::class.java))
            }

            layoutParams = LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            ).apply {
                setMargins(dp(4), dp(6), dp(4), dp(16))
            }
        }

        val editIcon = TextView(this).apply {
            text = "♙"
            textSize = 23f
            gravity = Gravity.CENTER
            setTextColor(getColor(R.color.hirovia_primary))
            background = HiroviaUi.rounded(this@ProfileActivity, Color.WHITE, 100, null, 0)
            layoutParams = LinearLayout.LayoutParams(dp(44), dp(44)).apply {
                setMargins(0, 0, dp(12), 0)
            }
        }

        val editText = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            layoutParams = LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f)
        }

        editText.addView(TextView(this).apply {
            text = "Editar perfil"
            textSize = 16f
            typeface = Typeface.DEFAULT_BOLD
            setTextColor(getColor(R.color.hirovia_text))
        })

        editText.addView(TextView(this).apply {
            text = "Nombre, frase y datos"
            textSize = 13f
            setTextColor(getColor(R.color.hirovia_muted))
            setPadding(0, dp(3), 0, 0)
        })

        val arrow = TextView(this).apply {
            text = "›"
            textSize = 26f
            setTextColor(getColor(R.color.hirovia_muted))
        }

        edit.addView(editIcon)
        edit.addView(editText)
        edit.addView(arrow)

        content.addView(edit)
    }
}

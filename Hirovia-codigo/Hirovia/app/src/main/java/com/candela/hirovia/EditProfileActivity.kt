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
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class EditProfileActivity : Activity() {

    private lateinit var auth: FirebaseAuth
    private lateinit var db: FirebaseFirestore

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        auth = FirebaseAuth.getInstance()
        db = FirebaseFirestore.getInstance()

        loadUserFromFirestore()
    }

    private fun loadUserFromFirestore() {
        val uid = auth.currentUser?.uid

        if (uid == null) {
            renderScreen()
            return
        }

        db.collection("users")
            .document(uid)
            .get()
            .addOnSuccessListener { document ->
                if (document.exists()) {
                    HiroviaStore.userName = document.getString("name") ?: HiroviaStore.userName
                    HiroviaStore.userEmail = document.getString("email") ?: getCurrentEmail()
                    HiroviaStore.personalPhrase =
                        document.getString("phrase") ?: HiroviaStore.personalPhrase
                    HiroviaStore.memberSince =
                        document.getString("memberSince") ?: HiroviaStore.memberSince

                    HiroviaUi.showToast(this, "Perfil cargado desde Firestore")
                } else {
                    HiroviaUi.showToast(this, "Perfil local cargado")
                }

                renderScreen()
            }
            .addOnFailureListener {
                HiroviaUi.showToast(this, "No se pudo cargar Firestore")
                renderScreen()
            }
    }

    private fun renderScreen() {
        HiroviaUi.internalScreen(this) { content ->
            content.setPadding(dp(22), dp(32), dp(22), dp(26))

            val back = TextView(this).apply {
                text = "‹  Volver al Perfil"
                textSize = 15f
                typeface = Typeface.DEFAULT_BOLD
                setTextColor(getColor(R.color.hirovia_primary_dark))
                setPadding(0, 0, 0, dp(18))
                isClickable = true
                setOnClickListener { finish() }
            }

            content.addView(back)

            val avatar = TextView(this).apply {
                text = HiroviaStore.firstInitial()
                textSize = 28f
                gravity = Gravity.CENTER
                typeface = Typeface.DEFAULT_BOLD
                setTextColor(Color.WHITE)
                background = HiroviaUi.gradient(
                    this@EditProfileActivity,
                    getColor(R.color.hirovia_primary),
                    getColor(R.color.hirovia_lilac),
                    24
                )
                layoutParams = LinearLayout.LayoutParams(dp(86), dp(86)).apply {
                    gravity = Gravity.CENTER_HORIZONTAL
                    setMargins(0, 0, 0, dp(12))
                }
            }

            content.addView(avatar)

            val nameTitle = TextView(this).apply {
                text = HiroviaStore.userName
                textSize = 22f
                gravity = Gravity.CENTER
                typeface = Typeface.create("serif", Typeface.BOLD)
                setTextColor(getColor(R.color.hirovia_text))
            }

            content.addView(nameTitle)

            val emailTitle = TextView(this).apply {
                text = getCurrentEmail()
                textSize = 14f
                gravity = Gravity.CENTER
                setTextColor(getColor(R.color.hirovia_muted))
                setPadding(0, dp(4), 0, dp(18))
            }

            content.addView(emailTitle)

            val infoCard = HiroviaUi.card(this, getColor(R.color.hirovia_card_alt), 24)

            infoCard.addView(profileInfo("NOMBRE", HiroviaStore.userName))
            infoCard.addView(profileInfo("EMAIL", getCurrentEmail()))
            infoCard.addView(profileInfo("MIEMBRO DESDE", HiroviaStore.memberSince))

            content.addView(infoCard)

            val phraseCard = HiroviaUi.card(this, getColor(R.color.hirovia_card_alt), 24)

            val phraseTop = LinearLayout(this).apply {
                orientation = LinearLayout.HORIZONTAL
                gravity = Gravity.CENTER_VERTICAL
            }

            phraseTop.addView(TextView(this).apply {
                text = "FRASE PERSONAL"
                textSize = 11f
                letterSpacing = 0.12f
                typeface = Typeface.DEFAULT_BOLD
                setTextColor(getColor(R.color.hirovia_muted))
                layoutParams = LinearLayout.LayoutParams(
                    0,
                    ViewGroup.LayoutParams.WRAP_CONTENT,
                    1f
                )
            })

            phraseTop.addView(TextView(this).apply {
                text = "✎"
                textSize = 18f
                setTextColor(getColor(R.color.hirovia_primary))
            })

            phraseCard.addView(phraseTop)

            phraseCard.addView(TextView(this).apply {
                text = "\"${HiroviaStore.personalPhrase}\""
                textSize = 16f
                typeface = Typeface.create("serif", Typeface.ITALIC)
                setTextColor(getColor(R.color.hirovia_text))
                setPadding(0, dp(12), 0, 0)
            })

            content.addView(phraseCard)

            content.addView(logoutButton())

            content.addView(deleteAccountButton())
        }
    }

    private fun profileInfo(label: String, value: String): LinearLayout {
        return LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(0, dp(8), 0, dp(12))

            addView(TextView(this@EditProfileActivity).apply {
                text = label
                textSize = 11f
                letterSpacing = 0.12f
                typeface = Typeface.DEFAULT_BOLD
                setTextColor(getColor(R.color.hirovia_muted))
            })

            addView(TextView(this@EditProfileActivity).apply {
                text = value
                textSize = 15f
                typeface = Typeface.DEFAULT_BOLD
                setTextColor(getColor(R.color.hirovia_text))
                setPadding(0, dp(4), 0, 0)
            })
        }
    }

    private fun logoutButton(): TextView {
        return TextView(this).apply {
            text = "↜  Cerrar sesión"
            textSize = 15f
            gravity = Gravity.CENTER
            typeface = Typeface.DEFAULT_BOLD
            setTextColor(getColor(R.color.hirovia_primary_dark))
            setPadding(0, dp(15), 0, dp(15))
            background = HiroviaUi.rounded(
                this@EditProfileActivity,
                getColor(R.color.hirovia_card),
                18,
                getColor(R.color.hirovia_border),
                1
            )
            isClickable = true
            setOnClickListener {
                closeSession()
            }
            layoutParams = LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            ).apply {
                setMargins(0, dp(8), 0, dp(12))
            }
        }
    }

    private fun deleteAccountButton(): TextView {
        return TextView(this).apply {
            text = "Eliminar cuenta"
            textSize = 15f
            gravity = Gravity.CENTER
            typeface = Typeface.DEFAULT_BOLD
            setTextColor(Color.parseColor("#BA5A5A"))
            setPadding(0, dp(15), 0, dp(15))
            background = HiroviaUi.rounded(
                this@EditProfileActivity,
                Color.parseColor("#FFF3F3"),
                18,
                Color.parseColor("#F0C5C5"),
                1
            )
            isClickable = true
            setOnClickListener {
                deleteAccount()
            }
            layoutParams = LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            ).apply {
                setMargins(0, 0, 0, dp(20))
            }
        }
    }

    private fun closeSession() {
        auth.signOut()

        HiroviaStore.userName = "Cande"
        HiroviaStore.userEmail = "admin@hirovia.com"

        HiroviaUi.showToast(this, "Sesión cerrada")

        val intent = Intent(this, LoginActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        startActivity(intent)
        finish()
    }

    private fun deleteAccount() {
        val user = auth.currentUser

        if (user == null) {
            HiroviaUi.showToast(this, "No hay una cuenta activa")
            goToLogin()
            return
        }

        user.delete()
            .addOnSuccessListener {
                HiroviaUi.showToast(this, "Cuenta eliminada")

                HiroviaStore.userName = "Cande"
                HiroviaStore.userEmail = "admin@hirovia.com"

                goToLogin()
            }
            .addOnFailureListener { error ->
                HiroviaUi.showToast(
                    this,
                    "No se pudo eliminar: ${
                        error.localizedMessage ?: "volvé a iniciar sesión e intentá otra vez"
                    }"
                )
            }
    }

    private fun goToLogin() {
        val intent = Intent(this, LoginActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        startActivity(intent)
        finish()
    }

    private fun getCurrentEmail(): String {
        return auth.currentUser?.email ?: HiroviaStore.userEmail
    }
}
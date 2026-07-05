package com.candela.hirovia

import android.app.Activity
import android.content.Intent
import android.graphics.Color
import android.graphics.Typeface
import android.os.Bundle
import android.view.Gravity
import android.view.ViewGroup
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore

class RegisterActivity : Activity() {

    private lateinit var auth: FirebaseAuth
    private lateinit var db: FirebaseFirestore

    private lateinit var nameInput: EditText
    private lateinit var emailInput: EditText
    private lateinit var passwordInput: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        auth = FirebaseAuth.getInstance()
        db = FirebaseFirestore.getInstance()

        renderScreen()
    }

    private fun renderScreen() {
        val scroll = ScrollView(this).apply {
            setBackgroundColor(getColor(R.color.hirovia_bg))
            isFillViewport = true
        }

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(28), dp(34), dp(28), dp(28))
            layoutParams = ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            )
        }

        val back = TextView(this).apply {
            text = "‹  Iniciar sesión"
            textSize = 16f
            typeface = Typeface.DEFAULT_BOLD
            setTextColor(getColor(R.color.hirovia_primary_dark))
            setPadding(0, 0, 0, dp(24))
            isClickable = true
            setOnClickListener {
                finish()
            }
        }

        root.addView(back)

        val logo = TextView(this).apply {
            text = "✦"
            textSize = 30f
            gravity = Gravity.CENTER
            setTextColor(Color.WHITE)
            background = HiroviaUi.gradient(
                this@RegisterActivity,
                getColor(R.color.hirovia_primary),
                getColor(R.color.hirovia_lilac),
                18
            )
            layoutParams = LinearLayout.LayoutParams(dp(58), dp(58)).apply {
                gravity = Gravity.CENTER_HORIZONTAL
            }
        }

        root.addView(logo)

        root.addView(TextView(this).apply {
            text = "Hirovia"
            textSize = 32f
            gravity = Gravity.CENTER
            typeface = Typeface.create("serif", Typeface.BOLD)
            setTextColor(getColor(R.color.hirovia_text))
            setPadding(0, dp(14), 0, 0)
        })

        root.addView(TextView(this).apply {
            text = "Crear cuenta"
            textSize = 32f
            typeface = Typeface.create("serif", Typeface.BOLD)
            setTextColor(getColor(R.color.hirovia_text))
            setPadding(0, dp(34), 0, 0)
        })

        root.addView(TextView(this).apply {
            text = "Empezá tu camino hacia la claridad"
            textSize = 14f
            setTextColor(getColor(R.color.hirovia_muted))
            setPadding(0, dp(6), 0, dp(28))
        })

        root.addView(HiroviaUi.smallLabel(this, "Nombre"))

        nameInput = HiroviaUi.input(this, "Tu nombre")
        root.addView(nameInput)

        root.addView(HiroviaUi.smallLabel(this, "Email"))

        emailInput = HiroviaUi.input(this, "hola@ejemplo.com").apply {
            inputType = android.text.InputType.TYPE_TEXT_VARIATION_EMAIL_ADDRESS
        }

        root.addView(emailInput)

        root.addView(HiroviaUi.smallLabel(this, "Contraseña"))

        passwordInput = HiroviaUi.input(this, "Mínimo 6 caracteres").apply {
            inputType =
                android.text.InputType.TYPE_CLASS_TEXT or
                        android.text.InputType.TYPE_TEXT_VARIATION_PASSWORD
        }

        root.addView(passwordInput)

        root.addView(HiroviaUi.softButton(this, "Crear mi cuenta") {
            registerUser()
        })

        val loginLink = TextView(this).apply {
            text = "¿Ya tenés cuenta? Iniciá sesión"
            textSize = 14f
            gravity = Gravity.CENTER
            typeface = Typeface.DEFAULT_BOLD
            setTextColor(getColor(R.color.hirovia_primary_dark))
            setPadding(0, dp(22), 0, dp(14))
            isClickable = true
            setOnClickListener {
                finish()
            }
        }

        root.addView(loginLink)

        root.addView(TextView(this).apply {
            text = "Hirovia · Tu espacio, tu ritmo"
            textSize = 12f
            gravity = Gravity.CENTER
            setTextColor(getColor(R.color.hirovia_muted))
            setPadding(0, dp(18), 0, 0)
        })

        scroll.addView(root)
        setContentView(scroll)
    }

    private fun registerUser() {
        val name = nameInput.text.toString().trim()
        val email = emailInput.text.toString().trim()
        val password = passwordInput.text.toString().trim()

        if (name.isEmpty() || email.isEmpty() || password.isEmpty()) {
            HiroviaUi.showToast(this, "Completá todos los campos")
            return
        }

        if (password.length < 6) {
            HiroviaUi.showToast(this, "La contraseña debe tener al menos 6 caracteres")
            return
        }

        HiroviaUi.showToast(this, "Creando cuenta...")

        auth.createUserWithEmailAndPassword(email, password)
            .addOnSuccessListener { result ->
                val uid = result.user?.uid

                if (uid == null) {
                    HiroviaUi.showToast(this, "No se pudo obtener el usuario")
                    return@addOnSuccessListener
                }

                val userData = hashMapOf(
                    "name" to name,
                    "email" to email,
                    "phrase" to "Cada día es una nueva oportunidad.",
                    "memberSince" to "Julio 2026"
                )

                db.collection("users")
                    .document(uid)
                    .set(userData)
                    .addOnSuccessListener {
                        HiroviaStore.userName = name
                        HiroviaStore.userEmail = email
                        HiroviaStore.personalPhrase = "Cada día es una nueva oportunidad."
                        HiroviaStore.memberSince = "Julio 2026"

                        HiroviaUi.showToast(this, "Cuenta creada correctamente")

                        startActivity(Intent(this, HomeActivity::class.java))
                        finish()
                    }
                    .addOnFailureListener { error ->
                        HiroviaUi.showToast(
                            this,
                            "Cuenta creada, pero no se guardó el perfil: ${
                                error.localizedMessage ?: "error"
                            }"
                        )

                        startActivity(Intent(this, HomeActivity::class.java))
                        finish()
                    }
            }
            .addOnFailureListener { error ->
                HiroviaUi.showToast(
                    this,
                    "No se pudo crear la cuenta: ${
                        error.localizedMessage ?: "intentá nuevamente"
                    }"
                )
            }
    }
}
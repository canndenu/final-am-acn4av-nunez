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

class LoginActivity : Activity() {

    private lateinit var auth: FirebaseAuth
    private lateinit var emailInput: EditText
    private lateinit var passwordInput: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        auth = FirebaseAuth.getInstance()


        renderScreen()
    }

    private fun renderScreen() {
        val scroll = ScrollView(this).apply {
            setBackgroundColor(getColor(R.color.hirovia_bg))
            isFillViewport = true
        }

        val root = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER_HORIZONTAL
            setPadding(dp(28), dp(60), dp(28), dp(28))
            layoutParams = ViewGroup.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            )
        }

        val logo = TextView(this).apply {
            text = "✦"
            textSize = 30f
            gravity = Gravity.CENTER
            setTextColor(Color.WHITE)
            background = HiroviaUi.gradient(
                this@LoginActivity,
                getColor(R.color.hirovia_primary),
                getColor(R.color.hirovia_lilac),
                18
            )
            layoutParams = LinearLayout.LayoutParams(dp(58), dp(58))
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
            text = "Tu espacio de claridad y avance personal"
            textSize = 14f
            gravity = Gravity.CENTER
            setTextColor(getColor(R.color.hirovia_muted))
            setPadding(0, dp(6), 0, dp(34))
        })

        root.addView(HiroviaUi.smallLabel(this, "Email"))

        emailInput = HiroviaUi.input(this, "hola@ejemplo.com").apply {
            inputType = android.text.InputType.TYPE_TEXT_VARIATION_EMAIL_ADDRESS
        }

        root.addView(emailInput)

        root.addView(HiroviaUi.smallLabel(this, "Contraseña"))

        passwordInput = HiroviaUi.input(this, "Mínimo 6 caracteres").apply {
            inputType =
                android.text.InputType.TYPE_CLASS_TEXT or android.text.InputType.TYPE_TEXT_VARIATION_PASSWORD
        }

        root.addView(passwordInput)

        root.addView(HiroviaUi.softButton(this, "Iniciar sesión") {
            loginUser()
        })

        val divider = TextView(this).apply {
            text = "o"
            textSize = 14f
            gravity = Gravity.CENTER
            setTextColor(getColor(R.color.hirovia_muted))
            setPadding(0, dp(20), 0, dp(12))
        }

        root.addView(divider)

        val createAccount = TextView(this).apply {
            text = "Crear una cuenta nueva"
            textSize = 14f
            gravity = Gravity.CENTER
            typeface = Typeface.DEFAULT_BOLD
            setTextColor(getColor(R.color.hirovia_primary_dark))
            setPadding(0, dp(12), 0, dp(18))
            isClickable = true
            setOnClickListener {
                startActivity(Intent(this@LoginActivity, RegisterActivity::class.java))
            }
        }

        root.addView(createAccount)

        root.addView(TextView(this).apply {
            text = "Hirovia · Tu espacio, tu ritmo"
            textSize = 12f
            gravity = Gravity.CENTER
            setTextColor(getColor(R.color.hirovia_muted))
            setPadding(0, dp(28), 0, 0)
        })

        scroll.addView(root)
        setContentView(scroll)
    }

    private fun loginUser() {
        val email = emailInput.text.toString().trim()
        val password = passwordInput.text.toString().trim()

        if (email.isEmpty() || password.isEmpty()) {
            HiroviaUi.showToast(this, "Completá email y contraseña")
            return
        }

        HiroviaUi.showToast(this, "Iniciando sesión...")

        auth.signInWithEmailAndPassword(email, password)
            .addOnSuccessListener {
                HiroviaStore.userEmail = email

                HiroviaUi.showToast(this, "Bienvenida a Hirovia")
                startActivity(Intent(this, HomeActivity::class.java))
                finish()
            }
            .addOnFailureListener { error ->
                HiroviaUi.showToast(
                    this,
                    "No se pudo iniciar sesión: ${error.localizedMessage ?: "revisá los datos"}"
                )
            }
    }
}
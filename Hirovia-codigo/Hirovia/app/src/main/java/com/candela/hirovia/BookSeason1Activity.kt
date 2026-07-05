package com.candela.hirovia

import android.app.Activity
import android.graphics.Color
import android.graphics.Typeface
import android.os.Bundle
import android.view.Gravity
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView

class BookSeason1Activity : Activity() {

    private var seasonNumber: String = "Temporada 1"
    private var seasonTitle: String = "Perdida, pero en movimiento"
    private var seasonSubtitle: String =
        "Descubrí por qué te sentís estancada, aunque tengas muchas ganas de avanzar."
    private var seasonKeyword: String = "Claridad · Enfoque · Avance · Inspiración · Bienestar"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        seasonNumber = intent.getStringExtra("seasonNumber") ?: seasonNumber
        seasonTitle = intent.getStringExtra("seasonTitle") ?: seasonTitle
        seasonSubtitle = intent.getStringExtra("seasonSubtitle") ?: seasonSubtitle
        seasonKeyword = intent.getStringExtra("seasonKeyword") ?: seasonKeyword

        HiroviaUi.internalScreen(this) { content ->
            content.setPadding(dp(22), dp(32), dp(22), dp(26))

            val back = TextView(this).apply {
                text = "‹  Volver al Libro de Hirovia"
                textSize = 15f
                typeface = Typeface.DEFAULT_BOLD
                setTextColor(getColor(R.color.hirovia_primary_dark))
                setPadding(0, 0, 0, dp(16))
                isClickable = true
                setOnClickListener { finish() }
            }

            content.addView(back)

            addCover(content)
            addIndex(content)

            addReadingSection(
                content,
                "Antes de empezar",
                "",
                listOf(
                    "Durante años pensé que mi problema era la falta de disciplina.",
                    "Pensé que me faltaba voluntad, organización y motivación. Pero estaba equivocada.",
                    "Lo que realmente me faltaba era dirección.",
                    "Tenía demasiadas ideas, demasiados objetivos y demasiados caminos posibles.",
                    "Y cuanto más intentaba resolver todo, más perdida me sentía.",
                    "Esta temporada no cuenta la historia de cómo encontré el éxito. Cuenta algo mucho más importante: la historia de cómo dejé de esperar y empecé.",
                    "Si hoy te sentís perdida, quiero que recuerdes algo: no estás atrasada, no estás fallando. Simplemente estás en una parte del camino donde todavía no podés ver el mapa completo.",
                    "Esta temporada no trata sobre encontrar todas las respuestas. Trata sobre encontrar una dirección."
                )
            )

            addReadingSection(
                content,
                "Introducción",
                "La historia antes del primer paso",
                listOf(
                    "Durante mucho tiempo pensé que mi problema era la falta de disciplina. Después creí que era la falta de organización. Más tarde pensé que simplemente todavía no había encontrado la idea correcta.",
                    "Me equivoqué. Lo que realmente me faltaba era una dirección.",
                    "Quizás, mientras lees estas páginas, te reconozcas en alguna parte de mi historia.",
                    "Tal vez también te sientas atrapada entre demasiadas ideas, demasiadas posibilidades y demasiados caminos abiertos al mismo tiempo, hasta terminar completamente inmóvil.",
                    "Yo estuve ahí. Durante años sentí una necesidad constante de avanzar, crear, aprender y mejorar cada aspecto de mi vida.",
                    "Quería emprender, estudiar, mejorar mi salud, dedicarme a mis hobbies y convertirme en la mejor versión de mí misma.",
                    "Sobre el papel sonaba admirable. En realidad, esa lista de sueños terminó convirtiéndose en una pesada manta que, en lugar de abrazarme, me asfixiaba.",
                    "Esta Temporada 1 de Hirovia no es un manual de autoayuda ni una guía de productividad perfecta. Es una conversación íntima sobre sentirse perdida, pero seguir en movimiento."
                )
            )

            addReadingSection(
                content,
                "Episodio 1",
                "Claridad · No me faltaban ganas",
                listOf(
                    "Durante mucho tiempo creí que no avanzaba porque no me esforzaba lo suficiente.",
                    "Me repetía que me faltaba disciplina, que era inconstante o que mis ganas no eran reales.",
                    "Pero con el tiempo entendí que la energía estaba ahí. El deseo de crear, mejorar y crecer era genuino.",
                    "Lo que fallaba no era la fuente de energía, sino el sistema de dirección.",
                    "Mis ganas eran como un río con mucha fuerza, pero sin cauce. Se desbordaban en muchas direcciones y no llegaban a ningún lugar concreto.",
                    "El problema no era la ausencia de ganas, sino la sobreabundancia de direcciones.",
                    "La ausencia de acción no siempre significa falta de deseo. Muchas veces significa sobrecarga, confusión y falta de un primer paso claro.",
                    "Reflexión: no te culpes por tener muchas ganas y no saber por dónde empezar. El desafío no es encontrar ganas, sino aprender a dirigirlas."
                )
            )

            addReadingSection(
                content,
                "Episodio 2",
                "Enfoque · El peso de querer hacerlo todo",
                listOf(
                    "Querer hacerlo todo puede parecer ambición, pero muchas veces se convierte en una carga.",
                    "Cada nuevo interés se vuelve una obligación. Cada idea nueva se convierte en otro pendiente mental.",
                    "El problema no es querer crecer, aprender o crear. El problema aparece cuando no existe un filtro para elegir qué importa ahora.",
                    "Intentar abarcarlo todo termina dejando poca energía para avanzar en algo real.",
                    "Aprendí que la productividad no se trata de hacer más cosas, sino de elegir mejor.",
                    "Decir que no a algunas posibilidades también es una forma de decirle que sí a tu dirección.",
                    "Reflexión: no tenés que ser todo al mismo tiempo. Elegir una cosa no significa perderte el resto; significa darte la oportunidad de avanzar."
                )
            )

            addReadingSection(
                content,
                "Episodio 3",
                "Avance · La trampa de la idea perfecta",
                listOf(
                    "Durante mucho tiempo esperé encontrar la idea perfecta.",
                    "Creía que cuando encontrara esa idea clara, brillante y segura, recién ahí iba a empezar.",
                    "Pero esa búsqueda era una forma elegante de no moverme.",
                    "La idea perfecta no existe. Existe una idea suficientemente buena para dar el primer paso.",
                    "El verdadero valor no está solo en la idea, sino en lo que aprendés cuando empezás a construirla.",
                    "Empezar imperfectamente te da información que ninguna planificación puede darte.",
                    "Reflexión: tu primera versión no tiene que ser tu obra maestra. Tiene que ser tu punto de partida."
                )
            )

            addReadingSection(
                content,
                "Episodio 4",
                "Avance · Por qué abandonamos",
                listOf(
                    "Muchas veces creemos que abandonamos porque somos vagas o inconstantes.",
                    "Pero en realidad abandonamos cuando el sistema que usamos nos exige más de lo que nos ayuda.",
                    "Abandonamos por expectativas irreales, por falta de propósito, por sistemas complejos, por no sentir progreso o por miedo a equivocarnos.",
                    "Si una app, agenda o método te genera más trabajo que claridad, tarde o temprano lo vas a dejar.",
                    "Por eso Hirovia nace desde una idea simple: acompañar sin aplastar.",
                    "Reflexión: abandonar no siempre es una falla personal. A veces es una señal de que necesitás un camino más simple y más humano."
                )
            )

            addReadingSection(
                content,
                "Episodio 5",
                "Avance · La sensación de avance",
                listOf(
                    "La sensación de avance no siempre aparece cuando terminamos algo enorme.",
                    "A veces aparece con un paso pequeño, con una tarea completada, con una decisión tomada o con una idea escrita.",
                    "Durante mucho tiempo confundí avanzar con tener todo perfectamente organizado.",
                    "Pero la verdadera sensación de avance nace cuando algo se mueve dentro de vos.",
                    "Cuando hacés una acción pequeña y reconocés: esto también cuenta.",
                    "Reflexión: no esperes a los grandes logros para sentir progreso. Cada paso pequeño también construye dirección."
                )
            )

            addReadingSection(
                content,
                "Episodio 6",
                "Inspiración · El nacimiento de Hirovia",
                listOf(
                    "Hirovia nació de una necesidad personal: encontrar una forma más simple y humana de volver a empezar.",
                    "No nació para enseñar desde un lugar perfecto. Nació para acompañar desde un proceso real.",
                    "Hirovia representa un camino. Un espacio para organizarte, inspirarte, registrar tus ideas y volver a tu dirección cuando te sentís perdida.",
                    "El nombre une la idea de viaje, camino y construcción personal.",
                    "Reflexión: a veces los proyectos más importantes nacen de una pregunta íntima: ¿qué necesitaba yo cuando me sentía perdida?"
                )
            )

            addReadingSection(
                content,
                "Episodio 7",
                "Bienestar · Una dirección",
                listOf(
                    "Llegar al final de esta temporada no significa tener todas las respuestas.",
                    "Significa haber encontrado algo más importante: una dirección.",
                    "La claridad no aparece antes del movimiento. La claridad aparece mientras caminamos.",
                    "Hirovia no se trata solo de hábitos, productividad o motivación. Se trata de claridad, enfoque, avance, inspiración y bienestar.",
                    "Hoy no necesitás resolver toda tu vida. Necesitás elegir un primer paso posible.",
                    "Reflexión final: no encontré todas las respuestas. Encontré una dirección. Y eso fue suficiente para empezar."
                )
            )
        }
    }

    private fun addCover(content: LinearLayout) {
        val cover = HiroviaUi.card(this, Color.WHITE, 28)
        cover.gravity = Gravity.CENTER_HORIZONTAL

        cover.addView(TextView(this).apply {
            text = "HIROVIA"
            textSize = 40f
            letterSpacing = 0.12f
            gravity = Gravity.CENTER
            typeface = Typeface.create("serif", Typeface.BOLD)
            setTextColor(getColor(R.color.hirovia_text))
        })

        cover.addView(TextView(this).apply {
            text = seasonNumber.uppercase()
            textSize = 12f
            letterSpacing = 0.16f
            gravity = Gravity.CENTER
            typeface = Typeface.DEFAULT_BOLD
            setTextColor(getColor(R.color.hirovia_primary_dark))
            setPadding(0, dp(6), 0, 0)
        })

        cover.addView(TextView(this).apply {
            text = seasonTitle
            textSize = 24f
            gravity = Gravity.CENTER
            typeface = Typeface.create("serif", Typeface.ITALIC)
            setTextColor(getColor(R.color.hirovia_primary_dark))
            setPadding(0, dp(4), 0, dp(14))
        })

        cover.addView(ImageView(this).apply {
            setImageResource(R.drawable.img_hirovia_camino)
            scaleType = ImageView.ScaleType.CENTER_CROP
            background = HiroviaUi.rounded(
                this@BookSeason1Activity,
                Color.parseColor("#4B1F24"),
                24,
                getColor(R.color.hirovia_border),
                1
            )
            clipToOutline = true
            layoutParams = LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                dp(210)
            )
        })

        cover.addView(TextView(this).apply {
            text = seasonKeyword
            textSize = 13f
            gravity = Gravity.CENTER
            typeface = Typeface.DEFAULT_BOLD
            setTextColor(getColor(R.color.hirovia_muted))
            setPadding(0, dp(16), 0, 0)
        })

        cover.addView(TextView(this).apply {
            text = "“No encontré todas las respuestas. Encontré una dirección.”"
            textSize = 15f
            gravity = Gravity.CENTER
            typeface = Typeface.create("serif", Typeface.ITALIC)
            setTextColor(getColor(R.color.hirovia_text))
            setPadding(0, dp(10), 0, 0)
        })

        cover.addView(TextView(this).apply {
            text = seasonSubtitle
            textSize = 14f
            gravity = Gravity.CENTER
            setLineSpacing(0f, 1.15f)
            setTextColor(getColor(R.color.hirovia_muted))
            setPadding(0, dp(12), 0, 0)
        })

        content.addView(cover)
    }

    private fun addIndex(content: LinearLayout) {
        content.addView(HiroviaUi.sectionTitle(this, "El camino de esta temporada"))

        val card = HiroviaUi.card(this, getColor(R.color.hirovia_card_alt), 26)

        val items = listOf(
            "01 · Claridad · No me faltaban ganas",
            "02 · Enfoque · El peso de querer hacerlo todo",
            "03 · Avance · La trampa de la idea perfecta",
            "04 · Avance · Por qué abandonamos",
            "05 · Avance · La sensación de avance",
            "06 · Inspiración · El nacimiento de Hirovia",
            "07 · Bienestar · Una dirección"
        )

        items.forEach { item ->
            card.addView(TextView(this).apply {
                text = item
                textSize = 14f
                typeface = Typeface.DEFAULT_BOLD
                setTextColor(getColor(R.color.hirovia_text))
                setPadding(0, dp(7), 0, dp(7))
            })
        }

        content.addView(card)
    }

    private fun addReadingSection(
        content: LinearLayout,
        title: String,
        tag: String,
        paragraphs: List<String>
    ) {
        val card = HiroviaUi.card(this, Color.WHITE, 26)

        card.addView(TextView(this).apply {
            text = title.uppercase()
            textSize = 12f
            letterSpacing = 0.10f
            typeface = Typeface.DEFAULT_BOLD
            setTextColor(getColor(R.color.hirovia_primary_dark))
        })

        if (tag.isNotBlank()) {
            card.addView(TextView(this).apply {
                text = tag
                textSize = 22f
                typeface = Typeface.create("serif", Typeface.BOLD)
                setTextColor(getColor(R.color.hirovia_text))
                setPadding(0, dp(6), 0, dp(8))
            })
        }

        paragraphs.forEach { paragraph ->
            card.addView(TextView(this).apply {
                text = paragraph
                textSize = 15f
                setLineSpacing(0f, 1.15f)
                setTextColor(getColor(R.color.hirovia_text))
                setPadding(0, dp(8), 0, dp(8))
            })
        }

        content.addView(card)
    }
}
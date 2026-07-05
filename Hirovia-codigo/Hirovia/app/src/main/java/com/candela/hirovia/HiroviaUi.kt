package com.candela.hirovia

import android.app.Activity
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.text.InputType
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Toast
import java.util.Locale

fun Context.dp(value: Int): Int = (value * resources.displayMetrics.density).toInt()

object HiroviaUi {
    const val TAB_HOME = "Inicio"
    const val TAB_TASKS = "Tareas"
    const val TAB_IDEAS = "Ideas"
    const val TAB_LIBRARY = "Lecturas"
    const val TAB_PROFILE = "Perfil"

    private data class NavItem(
        val label: String,
        val icon: String,
        val screen: Class<out Activity>
    )

    private fun navItems(): List<NavItem> = listOf(
        NavItem(TAB_HOME, "⌂", HomeActivity::class.java),
        NavItem(TAB_TASKS, "☑", TasksActivity::class.java),
        NavItem(TAB_IDEAS, "♢", IdeasActivity::class.java),
        NavItem(TAB_LIBRARY, "□", LibraryActivity::class.java),
        NavItem(TAB_PROFILE, "♡", ProfileActivity::class.java)
    )

    fun rounded(context: Context, color: Int, radiusDp: Int = 24, strokeColor: Int? = null, strokeDp: Int = 1): GradientDrawable {
        val drawable = GradientDrawable()
        drawable.shape = GradientDrawable.RECTANGLE
        drawable.cornerRadius = context.dp(radiusDp).toFloat()
        drawable.setColor(color)
        if (strokeColor != null) drawable.setStroke(context.dp(strokeDp), strokeColor)
        return drawable
    }

    fun gradient(context: Context, start: Int, end: Int, radiusDp: Int = 24): GradientDrawable {
        val drawable = GradientDrawable(GradientDrawable.Orientation.LEFT_RIGHT, intArrayOf(start, end))
        drawable.cornerRadius = context.dp(radiusDp).toFloat()
        return drawable
    }

    fun screen(activity: Activity, selectedTab: String, builder: (LinearLayout) -> Unit) {
        val root = LinearLayout(activity)
        root.orientation = LinearLayout.VERTICAL
        root.setBackgroundColor(activity.getColor(R.color.hirovia_bg))

        val scroll = ScrollView(activity)
        val scrollParams = LinearLayout.LayoutParams(
            ViewGroup.LayoutParams.MATCH_PARENT,
            0,
            1f
        )
        scroll.layoutParams = scrollParams
        scroll.isFillViewport = false

        val content = LinearLayout(activity)
        content.orientation = LinearLayout.VERTICAL
        content.setPadding(activity.dp(24), activity.dp(22), activity.dp(24), activity.dp(18))
        scroll.addView(content)

        builder(content)

        root.addView(scroll)
        root.addView(bottomNav(activity, selectedTab))
        activity.setContentView(root)
    }

    fun internalScreen(activity: Activity, builder: (LinearLayout) -> Unit) {
        val scroll = ScrollView(activity)
        scroll.setBackgroundColor(activity.getColor(R.color.hirovia_bg))

        val content = LinearLayout(activity)
        content.orientation = LinearLayout.VERTICAL
        content.setPadding(activity.dp(24), activity.dp(20), activity.dp(24), activity.dp(28))
        scroll.addView(content)

        builder(content)
        activity.setContentView(scroll)
    }

    fun title(context: Context, text: String, size: Float = 34f): TextView {
        return TextView(context).apply {
            this.text = text
            textSize = size
            setTextColor(context.getColor(R.color.hirovia_text))
            typeface = Typeface.create("serif", Typeface.BOLD)
        }
    }

    fun subtitle(context: Context, text: String): TextView {
        return TextView(context).apply {
            this.text = text
            textSize = 14f
            setTextColor(context.getColor(R.color.hirovia_muted))
            setPadding(0, context.dp(4), 0, context.dp(12))
        }
    }

    fun sectionTitle(context: Context, text: String): TextView {
        return TextView(context).apply {
            this.text = text.uppercase(LocaleSpanish)
            textSize = 13f
            letterSpacing = 0.08f
            setTextColor(context.getColor(R.color.hirovia_muted))
            typeface = Typeface.DEFAULT_BOLD
            setPadding(0, context.dp(22), 0, context.dp(10))
        }
    }

    fun card(context: Context, backgroundColor: Int? = null, radius: Int = 24): LinearLayout {
        return LinearLayout(context).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(context.dp(18), context.dp(16), context.dp(18), context.dp(16))
            background = rounded(
                context,
                backgroundColor ?: context.getColor(R.color.hirovia_card),
                radius,
                context.getColor(R.color.hirovia_border),
                1
            )
            layoutParams = LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            ).apply { setMargins(0, 0, 0, context.dp(14)) }
        }
    }

    fun softButton(context: Context, text: String, primary: Boolean = true, onClick: () -> Unit): TextView {
        return TextView(context).apply {
            this.text = text
            gravity = Gravity.CENTER
            textSize = 15f
            typeface = Typeface.DEFAULT_BOLD
            isClickable = true
            isFocusable = true
            minHeight = context.dp(52)
            setPadding(context.dp(14), context.dp(12), context.dp(14), context.dp(12))
            setTextColor(if (primary) Color.WHITE else context.getColor(R.color.hirovia_primary_dark))
            background = if (primary) {
                rounded(context, context.getColor(R.color.hirovia_primary), 18, null, 0)
            } else {
                rounded(context, context.getColor(R.color.hirovia_chip), 18, context.getColor(R.color.hirovia_border), 1)
            }
            setOnClickListener { onClick() }
        }
    }

    fun circleButton(context: Context, text: String, onClick: () -> Unit): TextView {
        return TextView(context).apply {
            this.text = text
            gravity = Gravity.CENTER
            textSize = 24f
            typeface = Typeface.DEFAULT_BOLD
            setTextColor(Color.WHITE)
            background = rounded(context, context.getColor(R.color.hirovia_primary), 100, null, 0)
            isClickable = true
            setOnClickListener { onClick() }
            layoutParams = LinearLayout.LayoutParams(context.dp(48), context.dp(48))
        }
    }

    fun input(context: Context, hint: String, lines: Int = 1): EditText {
        return EditText(context).apply {
            this.hint = hint
            textSize = 15f
            setTextColor(context.getColor(R.color.hirovia_text))
            setHintTextColor(context.getColor(R.color.hirovia_hint))
            background = rounded(context, Color.WHITE, 18, context.getColor(R.color.hirovia_border), 1)
            setPadding(context.dp(16), context.dp(10), context.dp(16), context.dp(10))
            minHeight = if (lines > 1) context.dp(96) else context.dp(54)
            setLines(lines)
            gravity = if (lines > 1) Gravity.TOP else Gravity.CENTER_VERTICAL
            inputType = if (lines > 1) InputType.TYPE_CLASS_TEXT or InputType.TYPE_TEXT_FLAG_MULTI_LINE else InputType.TYPE_CLASS_TEXT
            layoutParams = LinearLayout.LayoutParams(
                ViewGroup.LayoutParams.MATCH_PARENT,
                ViewGroup.LayoutParams.WRAP_CONTENT
            ).apply { setMargins(0, 0, 0, context.dp(12)) }
        }
    }

    fun smallLabel(context: Context, text: String): TextView {
        return TextView(context).apply {
            this.text = text.uppercase(LocaleSpanish)
            textSize = 11f
            letterSpacing = 0.08f
            setTextColor(context.getColor(R.color.hirovia_muted))
            typeface = Typeface.DEFAULT_BOLD
            setPadding(0, context.dp(8), 0, context.dp(4))
        }
    }

    fun body(context: Context, text: String, size: Float = 14f): TextView {
        return TextView(context).apply {
            this.text = text
            textSize = size
            setTextColor(context.getColor(R.color.hirovia_muted))
            setPadding(0, context.dp(4), 0, 0)
        }
    }

    fun emptyState(context: Context, text: String): TextView {
        return TextView(context).apply {
            this.text = text
            textSize = 15f
            gravity = Gravity.CENTER
            setTextColor(context.getColor(R.color.hirovia_muted))
            setPadding(context.dp(16), context.dp(18), context.dp(16), context.dp(18))
            background = rounded(context, context.getColor(R.color.hirovia_card), 22, context.getColor(R.color.hirovia_border), 1)
        }
    }

    fun backHeader(activity: Activity, content: LinearLayout, title: String, subtitle: String? = null) {
        val row = LinearLayout(activity).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
            setPadding(0, 0, 0, activity.dp(12))
        }
        val back = TextView(activity).apply {
            text = "‹"
            gravity = Gravity.CENTER
            textSize = 32f
            setTextColor(activity.getColor(R.color.hirovia_primary_dark))
            background = rounded(activity, Color.WHITE, 100, activity.getColor(R.color.hirovia_border), 1)
            isClickable = true
            setOnClickListener { activity.finish() }
            layoutParams = LinearLayout.LayoutParams(activity.dp(42), activity.dp(42)).apply {
                setMargins(0, 0, activity.dp(14), 0)
            }
        }
        val titleBox = LinearLayout(activity).apply {
            orientation = LinearLayout.VERTICAL
            layoutParams = LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f)
        }
        titleBox.addView(title(activity, title, 28f))
        if (subtitle != null) titleBox.addView(subtitle(activity, subtitle))
        row.addView(back)
        row.addView(titleBox)
        content.addView(row)
    }

    fun showToast(context: Context, message: String) {
        Toast.makeText(context, message, Toast.LENGTH_SHORT).show()
    }

    private fun bottomNav(activity: Activity, selectedTab: String): LinearLayout {
        val bar = LinearLayout(activity).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER
            setPadding(activity.dp(8), activity.dp(8), activity.dp(8), activity.dp(8))
            background = rounded(activity, activity.getColor(R.color.hirovia_nav_bg), 0, activity.getColor(R.color.hirovia_border), 1)
        }

        navItems().forEach { item ->
            val selected = item.label == selectedTab
            val view = TextView(activity).apply {
                text = "${item.icon}\n${item.label}"
                gravity = Gravity.CENTER
                textSize = 12f
                setLineSpacing(0f, 1.1f)
                setTextColor(if (selected) activity.getColor(R.color.hirovia_primary_dark) else activity.getColor(R.color.hirovia_muted))
                typeface = if (selected) Typeface.DEFAULT_BOLD else Typeface.DEFAULT
                background = if (selected) rounded(activity, Color.WHITE, 20, null, 0) else null
                isClickable = true
                setPadding(0, activity.dp(7), 0, activity.dp(7))
                layoutParams = LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f).apply {
                    setMargins(activity.dp(2), 0, activity.dp(2), 0)
                }
                setOnClickListener {
                    if (!selected) {
                        val intent = Intent(activity, item.screen)
                        intent.addFlags(Intent.FLAG_ACTIVITY_REORDER_TO_FRONT)
                        activity.startActivity(intent)
                    }
                }
            }
            bar.addView(view)
        }
        return bar
    }

    val LocaleSpanish: Locale = Locale("es", "AR")
}

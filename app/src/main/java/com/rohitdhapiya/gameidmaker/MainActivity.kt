package com.rohitdhapiya.gameidmaker

import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import android.widget.Toast
import androidx.activity.ComponentActivity

class MainActivity : ComponentActivity() {

    private val pageColor = Color.rgb(16, 18, 29)
    private val mutedColor = Color.rgb(166, 171, 190)

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        window.statusBarColor = pageColor
        window.navigationBarColor = pageColor
        window.decorView.systemUiVisibility = 0
        setContentView(createHomeScreen())
    }

    private fun createHomeScreen(): View {
        val scroll = ScrollView(this).apply {
            isFillViewport = true
            setBackgroundColor(pageColor)
            clipToPadding = false
        }

        val content = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(22), dp(22), dp(22), dp(28))
        }

        val topRow = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
        }

        val logo = TextView(this).apply {
            text = "🎮"
            textSize = 25f
            gravity = Gravity.CENTER
            background = rounded(Color.rgb(43, 39, 75), 18)
            layoutParams = LinearLayout.LayoutParams(dp(54), dp(54))
        }
        topRow.addView(logo)

        val brand = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(12), 0, 0, 0)
        }
        brand.addView(label("GAME ID MAKER", 17f, Color.WHITE, true))
        brand.addView(label("YOUR GAME. YOUR IDENTITY.", 10f, mutedColor, true))
        topRow.addView(brand, LinearLayout.LayoutParams(0, -2, 1f))

        val version = TextView(this).apply {
            text = "V 1.0"
            textSize = 10f
            setTextColor(Color.rgb(198, 185, 255))
            setPadding(dp(11), dp(7), dp(11), dp(7))
            background = rounded(Color.rgb(42, 35, 70), 30)
        }
        topRow.addView(version)
        content.addView(topRow)

        val hero = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(20), dp(22), dp(20), dp(22))
            background = GradientDrawable(
                GradientDrawable.Orientation.TL_BR,
                intArrayOf(Color.rgb(62, 48, 116), Color.rgb(34, 38, 73), Color.rgb(25, 31, 52))
            ).apply { cornerRadius = dp(24).toFloat() }
        }
        val eyebrow = label("CREATE • CUSTOMIZE • SHARE", 10f, Color.rgb(202, 190, 255), true)
        hero.addView(eyebrow)
        val heroTitle = label("Your Gaming ID,\nYour Style.", 29f, Color.WHITE, true)
        heroTitle.setPadding(0, dp(12), 0, dp(8))
        hero.addView(heroTitle)
        hero.addView(label("Turn your player profile screenshot into a stylish gaming ID card.", 13f, Color.rgb(218, 220, 235), false))
        val heroBadge = TextView(this).apply {
            text = "✦  EASY TO MAKE  •  READY TO SHARE"
            textSize = 9f
            setTextColor(Color.WHITE)
            setPadding(dp(12), dp(9), dp(12), dp(9))
            background = rounded(Color.argb(48, 255, 255, 255), 30)
        }
        val badgeParams = LinearLayout.LayoutParams(-2, -2)
        badgeParams.topMargin = dp(18)
        hero.addView(heroBadge, badgeParams)

        val heroParams = LinearLayout.LayoutParams(-1, -2)
        heroParams.topMargin = dp(25)
        content.addView(hero, heroParams)

        val sectionTitle = label("Choose Your Game", 20f, Color.WHITE, true)
        val sectionParams = LinearLayout.LayoutParams(-1, -2)
        sectionParams.topMargin = dp(28)
        content.addView(sectionTitle, sectionParams)
        content.addView(label("Select a game to create your player ID card.", 12f, mutedColor, false).apply {
            setPadding(0, dp(5), 0, dp(16))
        })

        content.addView(gameCard(
            "FREE FIRE",
            "🔥",
            "Create your custom Free Fire player card",
            "FREE FIRE MODE",
            intArrayOf(Color.rgb(111, 59, 27), Color.rgb(65, 35, 35)),
            Color.rgb(255, 173, 91)
        ) {
            Toast.makeText(this, "Free Fire card creator is coming next!", Toast.LENGTH_SHORT).show()
        })

        val bgmiParams = LinearLayout.LayoutParams(-1, -2)
        bgmiParams.topMargin = dp(14)
        content.addView(gameCard(
            "BGMI",
            "🎯",
            "Create your custom BGMI player card",
            "BATTLEGROUNDS MODE",
            intArrayOf(Color.rgb(34, 84, 79), Color.rgb(27, 49, 62)),
            Color.rgb(117, 224, 192)
        ) {
            Toast.makeText(this, "BGMI card creator is coming next!", Toast.LENGTH_SHORT).show()
        }, bgmiParams)

        val featuresTitle = label("Made for Gamers", 17f, Color.WHITE, true)
        val featuresParams = LinearLayout.LayoutParams(-1, -2)
        featuresParams.topMargin = dp(27)
        content.addView(featuresTitle, featuresParams)

        val featureBox = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(16), dp(14), dp(16), dp(14))
            background = rounded(Color.rgb(27, 30, 45), 18)
        }
        featureBox.addView(featureLine("✦", "Multiple stylish card templates"))
        featureBox.addView(featureLine("✎", "Edit player details before creating"))
        featureBox.addView(featureLine("↗", "Save and share your card as an image"))
        val featureParams = LinearLayout.LayoutParams(-1, -2)
        featureParams.topMargin = dp(13)
        content.addView(featureBox, featureParams)

        val footer = label("Independent fan-made utility • Not affiliated with Garena or KRAFTON.", 10f, Color.rgb(126, 132, 151), false)
        footer.gravity = Gravity.CENTER
        footer.setPadding(dp(8), dp(22), dp(8), dp(4))
        content.addView(footer)

        scroll.addView(content)
        return scroll
    }

    private fun gameCard(
        title: String,
        emoji: String,
        description: String,
        tag: String,
        colors: IntArray,
        accent: Int,
        onClick: () -> Unit
    ): View {
        val card = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(18), dp(17), dp(18), dp(17))
            background = GradientDrawable(GradientDrawable.Orientation.TL_BR, colors).apply {
                cornerRadius = dp(21).toFloat()
                setStroke(dp(1), Color.argb(65, 255, 255, 255))
            }
            isClickable = true
            isFocusable = true
            setOnClickListener { onClick() }
        }

        val top = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
        }
        val icon = TextView(this).apply {
            text = emoji
            textSize = 31f
            gravity = Gravity.CENTER
            background = rounded(Color.argb(45, 255, 255, 255), 15)
            layoutParams = LinearLayout.LayoutParams(dp(60), dp(60))
        }
        top.addView(icon)
        val details = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            setPadding(dp(14), 0, 0, 0)
        }
        details.addView(label(tag, 9f, accent, true))
        val name = label(title, 21f, Color.WHITE, true)
        name.setPadding(0, dp(4), 0, 0)
        details.addView(name)
        top.addView(details, LinearLayout.LayoutParams(0, -2, 1f))
        top.addView(label("›", 31f, Color.WHITE, true))
        card.addView(top)

        val desc = label(description, 12f, Color.rgb(231, 231, 238), false)
        desc.setPadding(0, dp(14), 0, dp(13))
        card.addView(desc)

        val action = TextView(this).apply {
            text = "CREATE ID CARD     →"
            textSize = 11f
            typeface = Typeface.DEFAULT_BOLD
            setTextColor(Color.rgb(28, 29, 39))
            gravity = Gravity.CENTER
            setPadding(dp(16), dp(13), dp(16), dp(13))
            background = rounded(accent, 13)
        }
        card.addView(action)
        return card
    }

    private fun featureLine(symbol: String, text: String): View {
        val row = LinearLayout(this).apply {
            orientation = LinearLayout.HORIZONTAL
            gravity = Gravity.CENTER_VERTICAL
            setPadding(0, dp(7), 0, dp(7))
        }
        row.addView(label(symbol, 17f, Color.rgb(178, 157, 255), true))
        val description = label(text, 12f, Color.rgb(220, 222, 235), false)
        description.setPadding(dp(12), 0, 0, 0)
        row.addView(description)
        return row
    }

    private fun label(text: String, size: Float, color: Int, bold: Boolean): TextView =
        TextView(this).apply {
            this.text = text
            textSize = size
            setTextColor(color)
            if (bold) typeface = Typeface.DEFAULT_BOLD
        }

    private fun rounded(color: Int, radiusDp: Int): GradientDrawable =
        GradientDrawable().apply {
            setColor(color)
            cornerRadius = dp(radiusDp).toFloat()
        }

    private fun dp(value: Int): Int = (value * resources.displayMetrics.density).toInt()
}

package com.customreport.settingspages

import android.content.Intent
import android.graphics.Color
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.os.Bundle
import android.view.Gravity
import android.view.View
import android.widget.ImageButton
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.customreport.generator.R

class SettingsActivity : AppCompatActivity() {

    private data class SettingItem(
        val key: String,
        val title: String,
        val subtitle: String,
        val activityClass: Class<*>
    )

    private data class SettingSection(
        val header: String,
        val items: List<SettingItem>
    )

    private val sections = listOf(
        SettingSection(
            "GENERAL & TOOLS",
            listOf(
                SettingItem("language", "Language", "Choose app display language", LanguageActivity::class.java),
                SettingItem("backup", "Backup & Restore", "Export or restore your forms & reports", BackupActivity::class.java),
                SettingItem("usage", "How to Use App", "Quick start workflow for forms & reports", UsageGuideActivity::class.java),
                SettingItem("guide", "User Guide", "Detailed guide for Studio, Canvas & PDF", UserGuideActivity::class.java)
            )
        ),
        SettingSection(
            "PRIVACY, SECURITY & COMPLIANCE",
            listOf(
                SettingItem("security", "Security", "App architecture & local data protection", SecurityInfoActivity::class.java),
                SettingItem("data_security", "Data Security", "Play Store Data Safety & storage policy", DataSecurityActivity::class.java),
                SettingItem("privacy", "Privacy Policy", "How your information is handled", PrivacyPolicyActivity::class.java),
                SettingItem("terms", "Terms of Service", "Usage terms, license & responsibilities", TermsOfServiceActivity::class.java),
                SettingItem("ownership", "App Ownership", "Publisher & intellectual property details", OwnershipActivity::class.java)
            )
        ),
        SettingSection(
            "COMMUNITY & SUPPORT",
            listOf(
                SettingItem("about", "About Us", "About Report Studio Pro & AmoSchools.com", AboutUsActivity::class.java),
                SettingItem("rating", "Rate App", "Rate Report Studio Pro on Google Play", RatingActivity::class.java),
                SettingItem("contact", "Contact Us", "Get support from AmoSchools.com", ContactActivity::class.java),
                SettingItem("feedback", "Send Feedback", "Share ideas or report an issue", FeedbackActivity::class.java)
            )
        )
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_settings)

        try {
            window.statusBarColor = 0xFF070B14.toInt()
        } catch (_: Exception) {
        }

        findViewById<ImageButton>(R.id.btnSettingsBack).setOnClickListener { finish() }

        val openPage = intent.getStringExtra("open_page")
        if (!openPage.isNullOrBlank()) {
            val match = sections.flatMap { it.items }.firstOrNull { it.key == openPage }
            if (match != null) {
                startActivity(Intent(this, match.activityClass))
            }
        }

        val container = findViewById<LinearLayout>(R.id.settingsListContainer)
        renderSections(container)
    }

    private fun renderSections(container: LinearLayout) {
        val density = resources.displayMetrics.density
        fun dp(v: Int) = (v * density).toInt()

        for (section in sections) {
            val headerTv = TextView(this).apply {
                text = section.header
                textSize = 12f
                setTypeface(null, Typeface.BOLD)
                setTextColor(Color.parseColor("#64748B"))
                setPadding(dp(4), dp(12), dp(4), dp(6))
            }
            container.addView(headerTv)

            val card = LinearLayout(this).apply {
                orientation = LinearLayout.VERTICAL
                background = GradientDrawable().apply {
                    setColor(Color.WHITE)
                    cornerRadius = dp(16).toFloat()
                    setStroke(dp(1), Color.parseColor("#E2E8F0"))
                }
            }

            section.items.forEachIndexed { idx, item ->
                val row = LinearLayout(this).apply {
                    orientation = LinearLayout.HORIZONTAL
                    gravity = Gravity.CENTER_VERTICAL
                    setPadding(dp(16), dp(14), dp(16), dp(14))
                    isClickable = true
                    isFocusable = true
                    setOnClickListener {
                        startActivity(Intent(this@SettingsActivity, item.activityClass))
                    }
                }

                val textCol = LinearLayout(this).apply {
                    orientation = LinearLayout.VERTICAL
                    layoutParams = LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f)
                }

                textCol.addView(TextView(this).apply {
                    text = item.title
                    textSize = 15f
                    setTypeface(null, Typeface.BOLD)
                    setTextColor(Color.parseColor("#0F172A"))
                })
                textCol.addView(TextView(this).apply {
                    text = item.subtitle
                    textSize = 12.5f
                    setTextColor(Color.parseColor("#64748B"))
                })

                val chevron = TextView(this).apply {
                    text = "›"
                    textSize = 20f
                    setTextColor(Color.parseColor("#94A3B8"))
                    setPadding(dp(8), 0, 0, 0)
                }

                row.addView(textCol)
                row.addView(chevron)
                card.addView(row)

                if (idx < section.items.lastIndex) {
                    card.addView(View(this).apply {
                        layoutParams = LinearLayout.LayoutParams(
                            LinearLayout.LayoutParams.MATCH_PARENT,
                            dp(1)
                        )
                        setBackgroundColor(Color.parseColor("#F1F5F9"))
                    })
                }
            }

            container.addView(card)
        }

        val footer = TextView(this).apply {
            text = "Report Studio Pro v1.0\npowered By - AmoSchools.com"
            textSize = 12f
            gravity = Gravity.CENTER
            setTypeface(null, Typeface.BOLD)
            setTextColor(Color.parseColor("#64748B"))
            setPadding(0, dp(24), 0, dp(16))
        }
        container.addView(footer)
    }
}

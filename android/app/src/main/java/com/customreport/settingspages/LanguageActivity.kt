package com.customreport.settingspages

import android.content.Context
import android.graphics.Color
import android.widget.Button
import android.widget.LinearLayout
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.Toast

class LanguageActivity : BaseInfoPageActivity() {
    override val pageTitle = "Language"
    override val pageHeading = "App Language"
    override val pageSubtitle = "Select your preferred display language for Report Studio Pro"
    override val pageBody =
        "Report Studio Pro supports multiple languages for form labels, report templates, and PDF exports. Choose your preferred interface language below:"

    private val languages = listOf(
        "en" to "English (Default)",
        "hi" to "हिन्दी (Hindi)",
        "or" to "ଓଡ଼ିଆ (Odia)",
        "es" to "Español (Spanish)",
        "fr" to "Français (French)"
    )

    override fun setupExtraContent(container: LinearLayout) {
        val prefs = getSharedPreferences("report_studio_prefs", Context.MODE_PRIVATE)
        val saved = prefs.getString("app_language", "en") ?: "en"

        val group = RadioGroup(this)
        languages.forEach { (code, label) ->
            val rb = RadioButton(this).apply {
                text = label
                tag = code
                textSize = 15f
                setTextColor(Color.parseColor("#0F172A"))
                setPadding(12, 16, 12, 16)
                isChecked = (code == saved)
            }
            group.addView(rb)
        }
        container.addView(group)

        val saveBtn = Button(this).apply {
            text = "Save Language Preference"
            setBackgroundColor(Color.parseColor("#4F46E5"))
            setTextColor(Color.WHITE)
            setOnClickListener {
                val checkedId = group.checkedRadioButtonId
                val selected = group.findViewById<RadioButton>(checkedId)?.tag?.toString() ?: "en"
                prefs.edit().putString("app_language", selected).apply()
                Toast.makeText(this@LanguageActivity, "Language saved: $selected", Toast.LENGTH_SHORT).show()
            }
        }
        container.addView(saveBtn)
    }
}

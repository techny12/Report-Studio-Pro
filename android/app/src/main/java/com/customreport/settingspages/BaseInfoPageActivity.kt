package com.customreport.settingspages

import android.os.Bundle
import android.widget.ImageButton
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.customreport.generator.R

abstract class BaseInfoPageActivity : AppCompatActivity() {

    protected abstract val pageTitle: String
    protected abstract val pageHeading: String
    protected abstract val pageSubtitle: String
    protected abstract val pageBody: String

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_info_page)

        try {
            window.statusBarColor = 0xFF070B14.toInt()
        } catch (_: Exception) {
        }

        findViewById<ImageButton>(R.id.btnBack).setOnClickListener { finish() }
        findViewById<TextView>(R.id.tvToolbarTitle).text = pageTitle
        findViewById<TextView>(R.id.tvPageHeading).text = pageHeading
        findViewById<TextView>(R.id.tvPageSubtitle).text = pageSubtitle
        findViewById<TextView>(R.id.tvPageBody).text = pageBody

        val extraContainer = findViewById<LinearLayout>(R.id.extraActionContainer)
        setupExtraContent(extraContainer)
    }

    protected open fun setupExtraContent(container: LinearLayout) {
        // Subclasses can add interactive buttons, inputs, or rating bars here
    }
}

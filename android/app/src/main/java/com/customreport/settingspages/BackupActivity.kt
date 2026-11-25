package com.customreport.settingspages

import android.graphics.Color
import android.widget.Button
import android.widget.LinearLayout
import android.widget.Toast

class BackupActivity : BaseInfoPageActivity() {
    override val pageTitle = "Backup & Restore"
    override val pageHeading = "Backup & Restore"
    override val pageSubtitle = "Keep your custom forms, templates, and report history safe"
    override val pageBody = """
All your forms, saved reports, and studio templates are stored locally on your device for speed and privacy.

How to Backup:
1. Open any Custom Form or Studio Template and tap Export JSON.
2. Save the .json backup file to your Downloads, Google Drive, or SD card.

How to Restore:
1. Open the Custom Form or Report Studio tab.
2. Tap "Import Form JSON" or "Import JSON" and pick your saved backup file.

Tip: Regular JSON backups protect your work when switching phones or reinstalling the app.
    """.trimIndent()

    override fun setupExtraContent(container: LinearLayout) {
        val btn = Button(this).apply {
            text = "Got It — Return to App"
            setBackgroundColor(Color.parseColor("#4F46E5"))
            setTextColor(Color.WHITE)
            setOnClickListener {
                Toast.makeText(this@BackupActivity, "Use Import/Export JSON inside Forms or Studio", Toast.LENGTH_SHORT).show()
                finish()
            }
        }
        container.addView(btn)
    }
}

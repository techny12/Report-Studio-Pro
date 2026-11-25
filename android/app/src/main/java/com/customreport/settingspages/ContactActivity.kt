package com.customreport.settingspages

import android.content.Intent
import android.graphics.Color
import android.net.Uri
import android.widget.Button
import android.widget.LinearLayout
import android.widget.Toast

class ContactActivity : BaseInfoPageActivity() {
    override val pageTitle = "Contact Us"
    override val pageHeading = "Contact AmoSchools.com"
    override val pageSubtitle = "We are here to help with Report Studio Pro & Duty Calendar"
    override val pageBody = """
Need assistance, custom enterprise templates, or technical support?

• Official Website: https://amoschools.com
• Support Email: support@amoschools.com
• Application: Report Studio Pro (com.customreport.generator)

Response Time: Usually within 24–48 business hours.
    """.trimIndent()

    override fun setupExtraContent(container: LinearLayout) {
        val emailBtn = Button(this).apply {
            text = "Email Support (support@amoschools.com)"
            setBackgroundColor(Color.parseColor("#4F46E5"))
            setTextColor(Color.WHITE)
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            ).apply { bottomMargin = 16 }
            setOnClickListener {
                val intent = Intent(Intent.ACTION_SENDTO).apply {
                    data = Uri.parse("mailto:support@amoschools.com")
                    putExtra(Intent.EXTRA_SUBJECT, "Support Request — Report Studio Pro")
                }
                try {
                    startActivity(intent)
                } catch (_: Exception) {
                    Toast.makeText(this@ContactActivity, "No email app found. Write to support@amoschools.com", Toast.LENGTH_LONG).show()
                }
            }
        }

        val webBtn = Button(this).apply {
            text = "Visit AmoSchools.com"
            setBackgroundColor(Color.parseColor("#0F172A"))
            setTextColor(Color.WHITE)
            setOnClickListener {
                try {
                    startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://amoschools.com")))
                } catch (_: Exception) {
                    Toast.makeText(this@ContactActivity, "Visit https://amoschools.com", Toast.LENGTH_SHORT).show()
                }
            }
        }

        container.addView(emailBtn)
        container.addView(webBtn)
    }
}

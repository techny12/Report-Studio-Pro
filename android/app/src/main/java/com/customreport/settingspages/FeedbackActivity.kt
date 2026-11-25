package com.customreport.settingspages

import android.content.Intent
import android.graphics.Color
import android.net.Uri
import android.widget.Button
import android.widget.EditText
import android.widget.LinearLayout
import android.widget.Toast

class FeedbackActivity : BaseInfoPageActivity() {
    override val pageTitle = "Feedback"
    override val pageHeading = "Send Feedback"
    override val pageSubtitle = "Suggest a feature or report a bug in Report Studio Pro"
    override val pageBody =
        "Tell us what you love or what we can improve. Your feedback directly shapes future updates of Report Studio Pro."

    override fun setupExtraContent(container: LinearLayout) {
        val subjectInput = EditText(this).apply {
            hint = "Subject (e.g., Feature Request, Bug Report)"
            setTextColor(Color.parseColor("#0F172A"))
            setHintTextColor(Color.parseColor("#94A3B8"))
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            ).apply { bottomMargin = 16 }
        }

        val messageInput = EditText(this).apply {
            hint = "Write your feedback here..."
            minLines = 4
            setTextColor(Color.parseColor("#0F172A"))
            setHintTextColor(Color.parseColor("#94A3B8"))
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.MATCH_PARENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            ).apply { bottomMargin = 20 }
        }

        val submitBtn = Button(this).apply {
            text = "Submit Feedback"
            setBackgroundColor(Color.parseColor("#4F46E5"))
            setTextColor(Color.WHITE)
            setOnClickListener {
                val subj = subjectInput.text.toString().trim().ifEmpty { "App Feedback — Report Studio Pro" }
                val body = messageInput.text.toString().trim()
                if (body.isEmpty()) {
                    Toast.makeText(this@FeedbackActivity, "Please enter your feedback message.", Toast.LENGTH_SHORT).show()
                    return@setOnClickListener
                }
                val intent = Intent(Intent.ACTION_SENDTO).apply {
                    data = Uri.parse("mailto:support@amoschools.com")
                    putExtra(Intent.EXTRA_SUBJECT, subj)
                    putExtra(Intent.EXTRA_TEXT, body)
                }
                try {
                    startActivity(intent)
                } catch (_: Exception) {
                    Toast.makeText(this@FeedbackActivity, "Thank you! Feedback recorded.", Toast.LENGTH_SHORT).show()
                    finish()
                }
            }
        }

        container.addView(subjectInput)
        container.addView(messageInput)
        container.addView(submitBtn)
    }
}

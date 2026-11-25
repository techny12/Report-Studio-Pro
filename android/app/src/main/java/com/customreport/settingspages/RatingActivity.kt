package com.customreport.settingspages

import android.content.Intent
import android.graphics.Color
import android.net.Uri
import android.widget.Button
import android.widget.LinearLayout
import android.widget.RatingBar
import android.widget.Toast

class RatingActivity : BaseInfoPageActivity() {
    override val pageTitle = "Rate App"
    override val pageHeading = "Rate Report Studio Pro"
    override val pageSubtitle = "Your feedback helps us improve Report Studio Pro"
    override val pageBody =
        "Enjoying Report Studio Pro? Tap the stars below or open Google Play Store to leave a rating and review."

    override fun setupExtraContent(container: LinearLayout) {
        val ratingBar = RatingBar(this).apply {
            numStars = 5
            stepSize = 1f
            rating = 5f
            layoutParams = LinearLayout.LayoutParams(
                LinearLayout.LayoutParams.WRAP_CONTENT,
                LinearLayout.LayoutParams.WRAP_CONTENT
            ).apply {
                bottomMargin = 24
            }
        }
        container.addView(ratingBar)

        val playBtn = Button(this).apply {
            text = "Rate on Google Play Store"
            setBackgroundColor(Color.parseColor("#4F46E5"))
            setTextColor(Color.WHITE)
            setOnClickListener {
                val pkg = packageName
                try {
                    startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("market://details?id=$pkg")))
                } catch (_: Exception) {
                    try {
                        startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://play.google.com/store/apps/details?id=$pkg")))
                    } catch (_: Exception) {
                        Toast.makeText(this@RatingActivity, "Thank you for your ${ratingBar.rating.toInt()}-star rating!", Toast.LENGTH_SHORT).show()
                    }
                }
            }
        }
        container.addView(playBtn)
    }
}

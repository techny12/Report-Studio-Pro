package com.customreport.generator

import android.content.Intent
import android.os.Bundle
import android.webkit.JavascriptInterface
import com.customreport.settingspages.SettingsActivity
import com.getcapacitor.BridgeActivity

class MainActivity : BridgeActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        setTheme(R.style.AppTheme_NoActionBar)
        super.onCreate(savedInstanceState)
        try {
            window.statusBarColor = 0xFF08183F.toInt()
            window.navigationBarColor = 0xFF08183F.toInt()
        } catch (_: Exception) {
        }
        try {
            bridge?.webView?.addJavascriptInterface(AndroidBridge(), "AndroidBridge")
        } catch (_: Exception) {
        }
    }

    inner class AndroidBridge {
        @JavascriptInterface
        fun openSettings() {
            runOnUiThread {
                startActivity(Intent(this@MainActivity, SettingsActivity::class.java))
            }
        }

        @JavascriptInterface
        fun openPage(pageKey: String) {
            runOnUiThread {
                val intent = Intent(this@MainActivity, SettingsActivity::class.java)
                intent.putExtra("open_page", pageKey)
                startActivity(intent)
            }
        }
    }
}

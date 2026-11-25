package com.customreport.settingspages

class SecurityInfoActivity : BaseInfoPageActivity() {
    override val pageTitle = "Security"
    override val pageHeading = "Application Security"
    override val pageSubtitle = "Local-first protection for your documents & forms"
    override val pageBody = """
Report Studio Pro is built with a privacy-first and security-conscious architecture:

• Offline-First Storage: Forms, entries, and report templates remain inside your device's sandboxed app storage.
• No Hidden Uploads: Your business, school, or inspection data is never uploaded to external servers without your action.
• Scoped File Sharing: Exports use Android's FileProvider with temporary URI permissions so only the app you choose can read exported files.
• Minimal Permissions: Only standard network access (for optional web fonts/links) is declared in the manifest.
    """.trimIndent()
}

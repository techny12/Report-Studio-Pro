package com.customreport.settingspages

class DataSecurityActivity : BaseInfoPageActivity() {
    override val pageTitle = "Data Security"
    override val pageHeading = "Data Safety & Security"
    override val pageSubtitle = "Google Play Data Safety Disclosure for Report Studio Pro"
    override val pageBody = """
Data Collection & Sharing:
• Personal Data Collected: None. Report Studio Pro does not require account registration and does not collect personal identifiers, location, or contacts.
• Data Shared with Third Parties: None.
• Data Processing: All form creation, report rendering, and PDF/PNG generation happen locally on your device.

Storage & Deletion:
• Your saved forms and report history are stored locally on your device.
• You can delete any form or report inside the app at any time, or clear all app data from Android Settings.
    """.trimIndent()
}

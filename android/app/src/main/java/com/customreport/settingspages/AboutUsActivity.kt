package com.customreport.settingspages

class AboutUsActivity : BaseInfoPageActivity() {
    override val pageTitle = "About Us"
    override val pageHeading = "About Report Studio Pro"
    override val pageSubtitle = "Version 1.0 • Package: com.customreport.generator"
    override val pageBody = """
Report Studio Pro is a modern mobile workspace for building custom data-entry forms, designing pixel-accurate reports, and exporting print-ready PDF and PNG documents offline.

Key Highlights:
• Custom Form Builder with 17+ field types & instant validation
• Report Studio Canvas with A4, Letter, Social, Photo & Custom Dimensions
• Offline-first architecture — your forms and reports stay on your device
• Fast PDF, PNG, CSV & JSON export

Produced by AmoSchools.com (creators of Duty Calendar & educational productivity tools).
    """.trimIndent()
}

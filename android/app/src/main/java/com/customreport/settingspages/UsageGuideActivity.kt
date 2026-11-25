package com.customreport.settingspages

class UsageGuideActivity : BaseInfoPageActivity() {
    override val pageTitle = "How to Use App"
    override val pageHeading = "How to Use Report Studio Pro"
    override val pageSubtitle = "Quick 3-step workflow to create forms & generate reports"
    override val pageBody = """
Step 1 — Create or Pick a Form
• Switch to the Custom Form tab at the bottom.
• Tap the + button or select a template from the Quick Form Gallery.
• Add fields (Text, Number, Date, Dropdown, Signature, Image, etc.) and save.

Step 2 — Fill Data & Save History
• Tap any saved form to enter values and generate a report record.
• All submitted entries appear in Report History for quick search and CSV export.

Step 3 — Design & Export in Report Studio
• Switch to the Report Studio tab.
• Pick a Starter Template or tap + to choose Paper Size (A4, Letter, or Custom Size).
• Bind form fields, customize layout, and export to high-resolution PDF or PNG.
    """.trimIndent()
}

package com.customreport.settingspages

class UserGuideActivity : BaseInfoPageActivity() {
    override val pageTitle = "User Guide"
    override val pageHeading = "Complete User Guide"
    override val pageSubtitle = "Detailed reference for Custom Forms, Canvas & Exports"
    override val pageBody = """
1. Custom Form Mode
• Your Forms: Manage custom schemas, edit fields, duplicate, or export as JSON.
• Report History: Search past submissions and export tabular data to CSV.
• View Switcher: Toggle between Grid View and Card/List View at the bottom section.

2. Report Studio Mode
• Paper & Canvas Sizes: Choose standard documents (A4, A3, Letter, Legal), social banners, photo prints, or select Custom Size at the top of the setup list (width × height in px, in, cm, mm, ft, m).
• Note: When Custom Size is selected, exact width and height are used directly without orientation override.
• Elements: Add headings, data tables, KPI cards, charts, shapes, and images.

3. Exporting & Sharing
• Export your finished design as a crisp multi-page PDF or PNG image ready for printing or sharing.
    """.trimIndent()
}

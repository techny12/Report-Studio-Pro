package com.customreport.settingspages

class TermsOfServiceActivity : BaseInfoPageActivity() {
    override val pageTitle = "Terms of Service"
    override val pageHeading = "Terms of Service"
    override val pageSubtitle = "Terms & Conditions for using Report Studio Pro"
    override val pageBody = """
By downloading or using Report Studio Pro ("the App"), you agree to these Terms of Service:

1. License to Use
AmoSchools.com grants you a personal, non-exclusive, non-transferable license to use Report Studio Pro for creating forms, designing reports, and exporting documents.

2. User Content & Responsibility
You retain full ownership and responsibility for all forms, data entries, images, and reports you create or export using the App.

3. Backups
Since data is stored locally on your device, you are responsible for exporting JSON backups of important forms and templates.

4. Disclaimer of Warranty
The App is provided "as is" without warranties of any kind. AmoSchools.com is not liable for data loss caused by device failure or accidental deletion.

5. Updates to Terms
We may update these terms from time to time. Continued use of the App constitutes acceptance of the updated terms.
    """.trimIndent()
}

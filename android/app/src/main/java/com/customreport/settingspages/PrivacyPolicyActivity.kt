package com.customreport.settingspages

class PrivacyPolicyActivity : BaseInfoPageActivity() {
    override val pageTitle = "Privacy Policy"
    override val pageHeading = "Privacy Policy"
    override val pageSubtitle = "Effective Date: 2026 • Report Studio Pro (com.customreport.generator)"
    override val pageBody = """
AmoSchools.com built Report Studio Pro as a productivity application. This page informs users of our policies regarding the collection, use, and disclosure of information.

1. Information Collection and Use
Report Studio Pro operates offline-first. We do not collect, transmit, or sell your personal data, form schemas, or generated reports. All content you create is stored locally on your device.

2. File Exports & Sharing
When you export a PDF, PNG, CSV, or JSON file, the file is saved or shared only to the destination you explicitly choose.

3. Third-Party Services
The app does not include advertising SDKs or third-party behavioral analytics trackers.

4. Children's Privacy
The app does not knowingly collect personally identifiable information from children under 13.

5. Contact Us
If you have any questions about this Privacy Policy, contact us at support@amoschools.com or visit https://amoschools.com.
    """.trimIndent()
}

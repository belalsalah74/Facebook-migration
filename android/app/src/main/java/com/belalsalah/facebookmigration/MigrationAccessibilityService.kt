package com.belalsalah.facebookmigration

import android.accessibilityservice.AccessibilityService
import android.view.accessibility.AccessibilityEvent

/** Passive UI observer scaffold. No unattended clicks, bulk actions, or security-check bypasses. */
class MigrationAccessibilityService : AccessibilityService() {
 override fun onAccessibilityEvent(event:AccessibilityEvent?) { /* Reserved for user-directed, visible workflows. */ }
 override fun onInterrupt() {}
}

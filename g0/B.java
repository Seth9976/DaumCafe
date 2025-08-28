package G0;

import android.view.accessibility.AccessibilityEvent;

public abstract class b {
    public static boolean a(AccessibilityEvent accessibilityEvent0) {
        return accessibilityEvent0.isAccessibilityDataSensitive();
    }

    public static void b(AccessibilityEvent accessibilityEvent0, boolean z) {
        accessibilityEvent0.setAccessibilityDataSensitive(z);
    }
}


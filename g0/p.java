package G0;

import android.graphics.Rect;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo.AccessibilityAction;
import android.view.accessibility.AccessibilityNodeInfo;
import java.time.Duration;

public abstract class p {
    public static AccessibilityNodeInfo.AccessibilityAction getActionScrollInDirection() {
        return AccessibilityNodeInfo.AccessibilityAction.ACTION_SCROLL_IN_DIRECTION;
    }

    public static void getBoundsInWindow(AccessibilityNodeInfo accessibilityNodeInfo0, Rect rect0) {
        accessibilityNodeInfo0.getBoundsInWindow(rect0);
    }

    public static CharSequence getContainerTitle(AccessibilityNodeInfo accessibilityNodeInfo0) {
        return accessibilityNodeInfo0.getContainerTitle();
    }

    public static long getMinDurationBetweenContentChangeMillis(AccessibilityNodeInfo accessibilityNodeInfo0) {
        return accessibilityNodeInfo0.getMinDurationBetweenContentChanges().toMillis();
    }

    public static boolean hasRequestInitialAccessibilityFocus(AccessibilityNodeInfo accessibilityNodeInfo0) {
        return accessibilityNodeInfo0.hasRequestInitialAccessibilityFocus();
    }

    public static boolean isAccessibilityDataSensitive(AccessibilityNodeInfo accessibilityNodeInfo0) {
        return accessibilityNodeInfo0.isAccessibilityDataSensitive();
    }

    public static void setAccessibilityDataSensitive(AccessibilityNodeInfo accessibilityNodeInfo0, boolean z) {
        accessibilityNodeInfo0.setAccessibilityDataSensitive(z);
    }

    public static void setBoundsInWindow(AccessibilityNodeInfo accessibilityNodeInfo0, Rect rect0) {
        accessibilityNodeInfo0.setBoundsInWindow(rect0);
    }

    public static void setContainerTitle(AccessibilityNodeInfo accessibilityNodeInfo0, CharSequence charSequence0) {
        accessibilityNodeInfo0.setContainerTitle(charSequence0);
    }

    public static void setMinDurationBetweenContentChangeMillis(AccessibilityNodeInfo accessibilityNodeInfo0, long v) {
        accessibilityNodeInfo0.setMinDurationBetweenContentChanges(Duration.ofMillis(v));
    }

    public static void setQueryFromAppProcessEnabled(AccessibilityNodeInfo accessibilityNodeInfo0, View view0, boolean z) {
        accessibilityNodeInfo0.setQueryFromAppProcessEnabled(view0, z);
    }

    public static void setRequestInitialAccessibilityFocus(AccessibilityNodeInfo accessibilityNodeInfo0, boolean z) {
        accessibilityNodeInfo0.setRequestInitialAccessibilityFocus(z);
    }
}


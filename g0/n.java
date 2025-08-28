package G0;

import android.view.accessibility.AccessibilityNodeInfo.RangeInfo;
import android.view.accessibility.AccessibilityNodeInfo;

public abstract class n {
    public static Object createRangeInfo(int v, float f, float f1, float f2) {
        return new AccessibilityNodeInfo.RangeInfo(v, f, f1, f2);
    }

    public static CharSequence getStateDescription(AccessibilityNodeInfo accessibilityNodeInfo0) {
        return accessibilityNodeInfo0.getStateDescription();
    }

    public static void setStateDescription(AccessibilityNodeInfo accessibilityNodeInfo0, CharSequence charSequence0) {
        accessibilityNodeInfo0.setStateDescription(charSequence0);
    }
}


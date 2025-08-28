package G0;

import android.os.Bundle;
import android.view.accessibility.AccessibilityNodeInfo;

public final class w extends v {
    @Override  // android.view.accessibility.AccessibilityNodeProvider
    public void addExtraDataToAccessibilityNodeInfo(int v, AccessibilityNodeInfo accessibilityNodeInfo0, String s, Bundle bundle0) {
        u u0 = u.wrap(accessibilityNodeInfo0);
        this.a.addExtraDataToAccessibilityNodeInfo(v, u0, s, bundle0);
    }
}


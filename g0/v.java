package G0;

import android.os.Bundle;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import java.util.List;

public abstract class v extends AccessibilityNodeProvider {
    public final x a;

    public v(x x0) {
        super();
        this.a = x0;
    }

    @Override  // android.view.accessibility.AccessibilityNodeProvider
    public AccessibilityNodeInfo createAccessibilityNodeInfo(int v) {
        u u0 = this.a.createAccessibilityNodeInfo(v);
        return u0 == null ? null : u0.unwrap();
    }

    // 去混淆评级： 低(20)
    @Override  // android.view.accessibility.AccessibilityNodeProvider
    public List findAccessibilityNodeInfosByText(String s, int v) {
        return null;
    }

    @Override  // android.view.accessibility.AccessibilityNodeProvider
    public AccessibilityNodeInfo findFocus(int v) {
        u u0 = this.a.findFocus(v);
        return u0 == null ? null : u0.unwrap();
    }

    @Override  // android.view.accessibility.AccessibilityNodeProvider
    public boolean performAction(int v, int v1, Bundle bundle0) {
        return this.a.performAction(v, v1, bundle0);
    }
}


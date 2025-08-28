package G0;

import android.os.Build.VERSION;
import android.view.accessibility.AccessibilityManager;
import java.util.List;

public abstract class i {
    @Deprecated
    public static boolean addAccessibilityStateChangeListener(AccessibilityManager accessibilityManager0, d d0) {
        return d0 == null ? false : accessibilityManager0.addAccessibilityStateChangeListener(new e());  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public static boolean addTouchExplorationStateChangeListener(AccessibilityManager accessibilityManager0, g g0) {
        return accessibilityManager0.addTouchExplorationStateChangeListener(new h(g0));
    }

    @Deprecated
    public static List getEnabledAccessibilityServiceList(AccessibilityManager accessibilityManager0, int v) {
        return accessibilityManager0.getEnabledAccessibilityServiceList(v);
    }

    @Deprecated
    public static List getInstalledAccessibilityServiceList(AccessibilityManager accessibilityManager0) {
        return accessibilityManager0.getInstalledAccessibilityServiceList();
    }

    public static boolean isRequestFromAccessibilityTool(AccessibilityManager accessibilityManager0) {
        return Build.VERSION.SDK_INT < 34 ? true : f.a(accessibilityManager0);
    }

    @Deprecated
    public static boolean isTouchExplorationEnabled(AccessibilityManager accessibilityManager0) {
        return accessibilityManager0.isTouchExplorationEnabled();
    }

    @Deprecated
    public static boolean removeAccessibilityStateChangeListener(AccessibilityManager accessibilityManager0, d d0) {
        return d0 == null ? false : accessibilityManager0.removeAccessibilityStateChangeListener(new e());  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public static boolean removeTouchExplorationStateChangeListener(AccessibilityManager accessibilityManager0, g g0) {
        return accessibilityManager0.removeTouchExplorationStateChangeListener(new h(g0));
    }
}


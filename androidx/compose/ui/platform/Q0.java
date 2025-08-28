package androidx.compose.ui.platform;

import android.view.accessibility.AccessibilityManager;

public final class q0 {
    public static final int $stable;
    public static final q0 INSTANCE;

    static {
        q0.INSTANCE = new q0();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final int getRecommendedTimeoutMillis(AccessibilityManager accessibilityManager0, int v, int v1) {
        return accessibilityManager0.getRecommendedTimeoutMillis(v, v1);
    }
}


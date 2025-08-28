package androidx.compose.ui.platform;

import android.content.Context;
import android.os.Build.VERSION;
import android.view.accessibility.AccessibilityManager;
import kotlin.jvm.internal.A;

public final class p implements n {
    public static final int $stable = 0;
    @Deprecated
    public static final int FlagContentControls = 4;
    @Deprecated
    public static final int FlagContentIcons = 1;
    @Deprecated
    public static final int FlagContentText = 2;
    public final AccessibilityManager a;

    static {
        new o(null);
        p.$stable = 8;
    }

    public p(Context context0) {
        super();
        Object object0 = context0.getSystemService("accessibility");
        A.checkNotNull(object0, "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
        this.a = (AccessibilityManager)object0;
    }

    @Override  // androidx.compose.ui.platform.n
    public long calculateRecommendedTimeoutMillis(long v, boolean z, boolean z1, boolean z2) {
        if(v >= 0x7FFFFFFFL) {
            return v;
        }
        if(z1) {
            z |= 2;
        }
        if(z2) {
            z |= 4;
        }
        AccessibilityManager accessibilityManager0 = this.a;
        if(Build.VERSION.SDK_INT >= 29) {
            int v1 = q0.INSTANCE.getRecommendedTimeoutMillis(accessibilityManager0, ((int)v), ((int)z));
            return v1 == 0x7FFFFFFF ? 0x7FFFFFFFFFFFFFFFL : ((long)v1);
        }
        return z2 && accessibilityManager0.isTouchExplorationEnabled() ? 0x7FFFFFFFFFFFFFFFL : v;
    }
}


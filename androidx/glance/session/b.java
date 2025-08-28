package androidx.glance.session;

import android.os.PowerManager;

public final class b {
    public static final b INSTANCE;

    static {
        b.INSTANCE = new b();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    // 去混淆评级： 低(20)
    public final boolean isLightIdleOrLowPowerStandby(PowerManager powerManager0) {
        return powerManager0.isLowPowerStandbyEnabled() || powerManager0.isDeviceLightIdleMode();
    }
}


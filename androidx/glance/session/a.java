package androidx.glance.session;

import android.os.PowerManager;

public final class a {
    public static final a INSTANCE;

    static {
        a.INSTANCE = new a();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final boolean isIdle(PowerManager powerManager0) {
        return powerManager0.isDeviceIdleMode();
    }
}


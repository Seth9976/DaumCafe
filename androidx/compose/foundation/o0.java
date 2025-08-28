package androidx.compose.foundation;

import android.os.Build.VERSION;

public final class o0 {
    public static final o0 a;

    static {
        o0.a = new o0();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final p0 getForCurrentPlatform() {
        if(!Z.isPlatformMagnifierSupported$default(0, 1, null)) {
            throw new UnsupportedOperationException("Magnifier is only supported on API level 28 and higher.");
        }
        return Build.VERSION.SDK_INT == 28 ? r0.INSTANCE : t0.INSTANCE;
    }
}


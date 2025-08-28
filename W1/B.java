package w1;

import android.os.Build.VERSION;

public final class b {
    public static final b INSTANCE;

    static {
        b.INSTANCE = new b();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final int version() {
        return Build.VERSION.SDK_INT < 30 ? 0 : a.INSTANCE.getAdServicesVersion();
    }
}


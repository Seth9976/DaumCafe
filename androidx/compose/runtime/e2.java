package androidx.compose.runtime;

import android.os.Trace;

public final class e2 {
    public static final int $stable;
    public static final e2 INSTANCE;

    static {
        e2.INSTANCE = new e2();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final Object beginSection(String s) {
        Trace.beginSection(s);
        return null;
    }

    public final void endSection(Object object0) {
        Trace.endSection();
    }
}


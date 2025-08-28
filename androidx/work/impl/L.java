package androidx.work.impl;

import A1.b;
import C1.d;
import kotlin.jvm.internal.A;

public final class l extends b {
    public static final l INSTANCE;

    static {
        l.INSTANCE = new l(3, 4);  // 初始化器: LA1/b;-><init>(II)V
    }

    @Override  // A1.b
    public void migrate(d d0) {
        A.checkNotNullParameter(d0, "db");
        d0.execSQL("\n    UPDATE workspec SET schedule_requested_at = 0\n    WHERE state NOT IN (2, 3, 5)\n        AND schedule_requested_at = -1\n        AND interval_duration <> 0\n    ");
    }
}


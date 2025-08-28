package androidx.work.impl;

import A1.b;
import C1.d;
import kotlin.jvm.internal.A;

public final class h extends b {
    public static final h INSTANCE;

    static {
        h.INSTANCE = new h(12, 13);  // 初始化器: LA1/b;-><init>(II)V
    }

    @Override  // A1.b
    public void migrate(d d0) {
        A.checkNotNullParameter(d0, "db");
        d0.execSQL("UPDATE workspec SET required_network_type = 0 WHERE required_network_type IS NULL ");
        d0.execSQL("UPDATE workspec SET content_uri_triggers = x\'\' WHERE content_uri_triggers is NULL");
    }
}


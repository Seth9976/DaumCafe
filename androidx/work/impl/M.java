package androidx.work.impl;

import A1.b;
import C1.d;
import kotlin.jvm.internal.A;

public final class m extends b {
    public static final m INSTANCE;

    static {
        m.INSTANCE = new m(4, 5);  // 初始化器: LA1/b;-><init>(II)V
    }

    @Override  // A1.b
    public void migrate(d d0) {
        A.checkNotNullParameter(d0, "db");
        d0.execSQL("ALTER TABLE workspec ADD COLUMN `trigger_content_update_delay` INTEGER NOT NULL DEFAULT -1");
        d0.execSQL("ALTER TABLE workspec ADD COLUMN `trigger_max_content_delay` INTEGER NOT NULL DEFAULT -1");
    }
}


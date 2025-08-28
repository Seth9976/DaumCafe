package androidx.work.impl;

import A1.b;
import C1.d;
import kotlin.jvm.internal.A;

public final class n extends b {
    public static final n INSTANCE;

    static {
        n.INSTANCE = new n(6, 7);  // 初始化器: LA1/b;-><init>(II)V
    }

    @Override  // A1.b
    public void migrate(d d0) {
        A.checkNotNullParameter(d0, "db");
        d0.execSQL("\n    CREATE TABLE IF NOT EXISTS `WorkProgress` (`work_spec_id` TEXT NOT NULL, `progress`\n    BLOB NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`)\n    REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )\n    ");
    }
}


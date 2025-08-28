package androidx.work.impl;

import A1.b;
import C1.d;
import kotlin.jvm.internal.A;

public final class k extends b {
    public static final k INSTANCE;

    static {
        k.INSTANCE = new k(1, 2);  // 初始化器: LA1/b;-><init>(II)V
    }

    @Override  // A1.b
    public void migrate(d d0) {
        A.checkNotNullParameter(d0, "db");
        d0.execSQL("\n    CREATE TABLE IF NOT EXISTS `SystemIdInfo` (`work_spec_id` TEXT NOT NULL, `system_id`\n    INTEGER NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`)\n    REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )\n    ");
        d0.execSQL("\n    INSERT INTO SystemIdInfo(work_spec_id, system_id)\n    SELECT work_spec_id, alarm_id AS system_id FROM alarmInfo\n    ");
        d0.execSQL("DROP TABLE IF EXISTS alarmInfo");
        d0.execSQL("\n                INSERT OR IGNORE INTO worktag(tag, work_spec_id)\n                SELECT worker_class_name AS tag, id AS work_spec_id FROM workspec\n                ");
    }
}


package Jb;

import net.daum.android.cafe.db.history.visit.VisitLogType;

public final class c {
    public static final int $stable;
    public static final c INSTANCE;

    static {
        c.INSTANCE = new c();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final String fromLogType(VisitLogType visitLogType0) {
        return visitLogType0 == null ? null : visitLogType0.toString();
    }

    public final VisitLogType toLogType(String s) {
        return s == null ? null : VisitLogType.valueOf(s);
    }
}


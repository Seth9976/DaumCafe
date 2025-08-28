package o8;

import m8.e;

public final class c {
    public static final c INSTANCE;
    public static final m8.c a;

    static {
        c.INSTANCE = new c();  // 初始化器: Ljava/lang/Object;-><init>()V
        c.a = e.booleanFirst();
        e.booleanAfter(e.booleanFirst());
    }

    public final m8.c getIS_MOVED_FROM_INTERFACE_COMPANION() {
        return c.a;
    }
}


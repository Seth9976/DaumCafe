package n1;

import kotlin.jvm.internal.A;

public final class a extends c {
    public static final a INSTANCE;

    static {
        a.INSTANCE = new a();  // 初始化器: Ln1/c;-><init>()V
    }

    @Override  // n1.c
    public Object get(b b0) {
        A.checkNotNullParameter(b0, "key");
        return null;
    }
}


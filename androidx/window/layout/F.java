package androidx.window.layout;

import kotlin.jvm.internal.A;

public final class f implements K {
    public static final f INSTANCE;

    static {
        f.INSTANCE = new f();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // androidx.window.layout.K
    public J decorate(J j0) {
        A.checkNotNullParameter(j0, "tracker");
        return j0;
    }
}


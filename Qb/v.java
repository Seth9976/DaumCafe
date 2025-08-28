package Qb;

import kotlin.jvm.internal.A;
import okhttp3.h0;

public final class v {
    public static final int $stable;
    public static final v INSTANCE;

    static {
        v.INSTANCE = new v();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final h0 provideProgressInterceptor() {
        return new n();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public static final void register(String s, t t0) {
        A.checkNotNullParameter(s, "url");
        A.checkNotNullParameter(t0, "listener");
        q.Companion.register(s, t0);
    }

    public static final void unregister(String s) {
        q.Companion.unregister(s);
    }
}


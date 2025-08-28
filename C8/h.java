package c8;

import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.name.c;
import kotlin.reflect.jvm.internal.impl.types.T;

public final class h implements i {
    public static final h INSTANCE;

    static {
        h.INSTANCE = new h();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // c8.i
    public T transformPlatformType(c c0, T t0) {
        A.checkNotNullParameter(c0, "classId");
        A.checkNotNullParameter(t0, "computedType");
        return t0;
    }
}


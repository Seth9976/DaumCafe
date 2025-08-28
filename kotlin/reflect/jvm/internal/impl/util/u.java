package kotlin.reflect.jvm.internal.impl.util;

import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.m;

public final class u implements v {
    public static final u INSTANCE;

    static {
        u.INSTANCE = new u();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // kotlin.reflect.jvm.internal.impl.util.v
    public boolean isInFriendModule(m m0, m m1) {
        A.checkNotNullParameter(m0, "what");
        A.checkNotNullParameter(m1, "from");
        return true;
    }
}


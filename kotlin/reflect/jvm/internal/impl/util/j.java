package kotlin.reflect.jvm.internal.impl.util;

import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.L;

public final class J extends K {
    public static final J INSTANCE;

    static {
        J.INSTANCE = new J("must have a single value parameter", null);  // 初始化器: Lkotlin/reflect/jvm/internal/impl/util/K;-><init>(Ljava/lang/String;Lkotlin/jvm/internal/s;)V
    }

    @Override  // kotlin.reflect.jvm.internal.impl.util.K
    public boolean check(L l0) {
        A.checkNotNullParameter(l0, "functionDescriptor");
        return l0.getValueParameters().size() == 1;
    }
}


package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.c;

public final class o implements p {
    public static final o INSTANCE;

    static {
        o.INSTANCE = new o();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // kotlin.reflect.jvm.internal.impl.load.java.p
    public void reportClass(c c0) {
        A.checkNotNullParameter(c0, "classDescriptor");
    }
}


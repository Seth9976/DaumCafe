package c8;

import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.m0;

public final class d implements f {
    public static final d INSTANCE;

    static {
        d.INSTANCE = new d();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // c8.f
    public boolean isFunctionAvailable(kotlin.reflect.jvm.internal.impl.descriptors.f f0, m0 m00) {
        A.checkNotNullParameter(f0, "classDescriptor");
        A.checkNotNullParameter(m00, "functionDescriptor");
        return true;
    }
}


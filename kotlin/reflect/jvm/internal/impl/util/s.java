package kotlin.reflect.jvm.internal.impl.util;

import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.L;

public final class s extends t {
    public static final s INSTANCE;

    static {
        s.INSTANCE = new s("must be a member or an extension function", null);  // 初始化器: Lkotlin/reflect/jvm/internal/impl/util/t;-><init>(Ljava/lang/String;Lkotlin/jvm/internal/s;)V
    }

    @Override  // kotlin.reflect.jvm.internal.impl.util.t
    public boolean check(L l0) {
        A.checkNotNullParameter(l0, "functionDescriptor");
        return l0.getDispatchReceiverParameter() != null || l0.getExtensionReceiverParameter() != null;
    }
}


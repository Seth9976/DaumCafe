package kotlin.reflect.jvm.internal.impl.descriptors;

import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.types.L;

public final class j {
    public static final j INSTANCE;

    static {
        j.INSTANCE = new j();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public static final boolean canBeUsedForConstVal(L l0) {
        A.checkNotNullParameter(l0, "type");
        return k.canBeUsedForConstVal(l0);
    }
}


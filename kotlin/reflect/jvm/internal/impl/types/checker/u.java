package kotlin.reflect.jvm.internal.impl.types.checker;

import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.types.U0;
import kotlin.reflect.jvm.internal.impl.types.d;

public final class u {
    public static final u INSTANCE;

    static {
        u.INSTANCE = new u();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final boolean strictEqualTypes(U0 u00, U0 u01) {
        A.checkNotNullParameter(u00, "a");
        A.checkNotNullParameter(u01, "b");
        return d.INSTANCE.strictEqualTypes(t.INSTANCE, u00, u01);
    }
}


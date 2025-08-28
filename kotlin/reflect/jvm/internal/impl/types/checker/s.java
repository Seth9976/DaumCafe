package kotlin.reflect.jvm.internal.impl.types.checker;

import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.types.I;
import kotlin.reflect.jvm.internal.impl.types.T;
import kotlin.reflect.jvm.internal.impl.types.U0;
import kotlin.reflect.jvm.internal.impl.types.c;
import kotlin.reflect.jvm.internal.impl.types.s0;
import kotlin.reflect.jvm.internal.impl.types.w0;

public final class s {
    public static final s INSTANCE;

    static {
        s.INSTANCE = new s();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final boolean isSubtypeOfAny(U0 u00) {
        A.checkNotNullParameter(u00, "type");
        w0 w00 = t.INSTANCE.newTypeCheckerState(false, true);
        T t0 = I.lowerIfFlexible(u00);
        return c.INSTANCE.hasNotNullSupertype(w00, t0, s0.INSTANCE);
    }
}


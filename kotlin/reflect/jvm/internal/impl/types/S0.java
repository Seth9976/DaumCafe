package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.A;
import x8.g;
import x8.i;

public final class s0 extends v0 {
    public static final s0 INSTANCE;

    static {
        s0.INSTANCE = new s0(null);  // 初始化器: Lkotlin/reflect/jvm/internal/impl/types/v0;-><init>(Lkotlin/jvm/internal/s;)V
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.v0
    public i transformType(w0 w00, g g0) {
        A.checkNotNullParameter(w00, "state");
        A.checkNotNullParameter(g0, "type");
        return w00.getTypeSystemContext().lowerBoundIfFlexible(g0);
    }
}


package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.A;
import x8.g;
import x8.i;

public final class t0 extends v0 {
    public static final t0 INSTANCE;

    static {
        t0.INSTANCE = new t0(null);  // 初始化器: Lkotlin/reflect/jvm/internal/impl/types/v0;-><init>(Lkotlin/jvm/internal/s;)V
    }

    public Void transformType(w0 w00, g g0) {
        A.checkNotNullParameter(w00, "state");
        A.checkNotNullParameter(g0, "type");
        throw new UnsupportedOperationException("Should not be called");
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.v0
    public i transformType(w0 w00, g g0) {
        return (i)this.transformType(w00, g0);
    }
}


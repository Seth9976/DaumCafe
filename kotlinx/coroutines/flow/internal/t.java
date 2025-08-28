package kotlinx.coroutines.flow.internal;

import U7.q;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.M;

public abstract class t {
    public static final q a;

    static {
        A.checkNotNull(SafeCollectorKt.emitFun.1.INSTANCE, "null cannot be cast to non-null type kotlin.Function3<kotlinx.coroutines.flow.FlowCollector<kotlin.Any?>, kotlin.Any?, kotlin.coroutines.Continuation<kotlin.Unit>, kotlin.Any?>");
        t.a = (q)M.beforeCheckcastToFunctionOfArity(SafeCollectorKt.emitFun.1.INSTANCE, 3);
    }

    public static final q access$getEmitFun$p() {
        return t.a;
    }
}


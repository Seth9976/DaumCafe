package kotlin.reflect.jvm.internal.impl.resolve.constants;

import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.U;
import kotlin.reflect.jvm.internal.impl.types.L;
import kotlin.reflect.jvm.internal.impl.types.T;

public final class y extends s {
    public y(long v) {
        super(v);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.constants.g
    public L getType(U u0) {
        return this.getType(u0);
    }

    public T getType(U u0) {
        A.checkNotNullParameter(u0, "module");
        T t0 = u0.getBuiltIns().getLongType();
        A.checkNotNullExpressionValue(t0, "module.builtIns.longType");
        return t0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.constants.g
    public String toString() {
        return ((Number)this.getValue()).longValue() + ".toLong()";
    }
}


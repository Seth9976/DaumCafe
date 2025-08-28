package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.A;

public final class O extends v {
    public O(T t0) {
        A.checkNotNullParameter(t0, "delegate");
        super(t0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.u
    public boolean isMarkedNullable() {
        return false;
    }

    public O replaceDelegate(T t0) {
        A.checkNotNullParameter(t0, "delegate");
        return new O(t0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.u
    public u replaceDelegate(T t0) {
        return this.replaceDelegate(t0);
    }
}


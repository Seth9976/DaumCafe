package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.A;

public final class V extends v {
    public final m0 d;

    public V(T t0, m0 m00) {
        A.checkNotNullParameter(t0, "delegate");
        A.checkNotNullParameter(m00, "attributes");
        super(t0);
        this.d = m00;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.u
    public m0 getAttributes() {
        return this.d;
    }

    public V replaceDelegate(T t0) {
        A.checkNotNullParameter(t0, "delegate");
        return new V(t0, this.getAttributes());
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.u
    public u replaceDelegate(T t0) {
        return this.replaceDelegate(t0);
    }
}


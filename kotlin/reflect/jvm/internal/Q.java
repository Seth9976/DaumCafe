package kotlin.reflect.jvm.internal;

import kotlin.jvm.internal.A;

public final class q extends r {
    public final l a;
    public final l b;

    public q(l l0, l l1) {
        A.checkNotNullParameter(l0, "getterSignature");
        super(null);
        this.a = l0;
        this.b = l1;
    }

    @Override  // kotlin.reflect.jvm.internal.r
    public String asString() {
        return this.a.asString();
    }

    public final l getGetterSignature() {
        return this.a;
    }

    public final l getSetterSignature() {
        return this.b;
    }
}


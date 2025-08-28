package kotlin.reflect;

import kotlin.jvm.internal.s;

public final class C {
    public C(s s0) {
        super();
    }

    public final E contravariant(A a0) {
        kotlin.jvm.internal.A.checkNotNullParameter(a0, "type");
        return new E(KVariance.IN, a0);
    }

    public final E covariant(A a0) {
        kotlin.jvm.internal.A.checkNotNullParameter(a0, "type");
        return new E(KVariance.OUT, a0);
    }

    public final E getSTAR() {
        return E.star;
    }

    public static void getStar$annotations() {
    }

    public final E invariant(A a0) {
        kotlin.jvm.internal.A.checkNotNullParameter(a0, "type");
        return new E(KVariance.INVARIANT, a0);
    }
}


package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.A;

public abstract class o0 {
    public static final p getCustomTypeParameter(L l0) {
        A.checkNotNullParameter(l0, "<this>");
        U0 u00 = l0.unwrap();
        p p0 = u00 instanceof p ? ((p)u00) : null;
        return p0 == null || !p0.isTypeParameter() ? null : p0;
    }

    public static final boolean isCustomTypeParameter(L l0) {
        A.checkNotNullParameter(l0, "<this>");
        U0 u00 = l0.unwrap();
        p p0 = u00 instanceof p ? ((p)u00) : null;
        return p0 == null ? false : p0.isTypeParameter();
    }
}


package androidx.work.impl.model;

import kotlin.jvm.internal.A;

public abstract class q0 {
    public static final w generationalId(K k0) {
        A.checkNotNullParameter(k0, "<this>");
        return new w(k0.id, k0.getGeneration());
    }
}


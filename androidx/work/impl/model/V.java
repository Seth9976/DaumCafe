package androidx.work.impl.model;

import kotlin.jvm.internal.A;

public abstract class v {
    public static final o systemIdInfo(w w0, int v) {
        A.checkNotNullParameter(w0, "generationalId");
        return new o(w0.getWorkSpecId(), w0.getGeneration(), v);
    }
}


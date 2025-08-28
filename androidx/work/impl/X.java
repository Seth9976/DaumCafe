package androidx.work.impl;

import androidx.work.impl.model.w;
import kotlin.jvm.internal.A;

public final class x {
    public final w a;

    public x(w w0) {
        A.checkNotNullParameter(w0, "id");
        super();
        this.a = w0;
    }

    public final w getId() {
        return this.a;
    }
}


package androidx.activity.result;

import j.b;
import kotlin.jvm.internal.A;

public final class h {
    public final c a;
    public final b b;

    public h(c c0, b b0) {
        A.checkNotNullParameter(c0, "callback");
        A.checkNotNullParameter(b0, "contract");
        super();
        this.a = c0;
        this.b = b0;
    }

    public final c getCallback() {
        return this.a;
    }

    public final b getContract() {
        return this.b;
    }
}


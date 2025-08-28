package androidx.fragment.app;

import kotlin.jvm.internal.A;

public final class b0 {
    public final r0 a;
    public final boolean b;

    public b0(r0 r00, boolean z) {
        A.checkNotNullParameter(r00, "callback");
        super();
        this.a = r00;
        this.b = z;
    }

    public final r0 getCallback() {
        return this.a;
    }

    public final boolean getRecursive() {
        return this.b;
    }
}


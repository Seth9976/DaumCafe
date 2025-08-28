package androidx.lifecycle;

import kotlin.jvm.internal.A;

public final class g implements C {
    public final q[] b;

    public g(q[] arr_q) {
        A.checkNotNullParameter(arr_q, "generatedAdapters");
        super();
        this.b = arr_q;
    }

    @Override  // androidx.lifecycle.C
    public void onStateChanged(F f0, Lifecycle.Event lifecycle$Event0) {
        A.checkNotNullParameter(f0, "source");
        A.checkNotNullParameter(lifecycle$Event0, "event");
        new W();
        q[] arr_q = this.b;
        if(arr_q.length <= 0) {
            return;
        }
        q q0 = arr_q[0];
        throw null;
    }
}


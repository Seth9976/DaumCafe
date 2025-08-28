package kotlinx.coroutines.internal;

import kotlin.coroutines.m;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.q1;

public final class Y {
    public final Object[] a;
    public final q1[] b;
    public int c;
    public final m context;

    public Y(m m0, int v) {
        super();
        this.context = m0;
        this.a = new Object[v];
        this.b = new q1[v];
    }

    public final void append(q1 q10, Object object0) {
        int v = this.c;
        this.a[v] = object0;
        this.c = v + 1;
        A.checkNotNull(q10, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
        this.b[v] = q10;
    }

    public final void restore(m m0) {
        q1[] arr_q1 = this.b;
        int v = arr_q1.length - 1;
        if(v >= 0) {
            while(true) {
                q1 q10 = arr_q1[v];
                A.checkNotNull(q10);
                q10.restoreThreadContext(m0, this.a[v]);
                if(v - 1 < 0) {
                    break;
                }
                --v;
            }
        }
    }
}


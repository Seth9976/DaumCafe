package androidx.concurrent.futures;

import kotlin.jvm.internal.z;

public final class f extends z {
    @Override  // kotlin.jvm.internal.z
    public final boolean b(h h0, c c0, c c1) {
        __monitor_enter(h0);
        if(h0.c == c0) {
            h0.c = c1;
            __monitor_exit(h0);
            return true;
        }
        __monitor_exit(h0);
        return false;
    }

    @Override  // kotlin.jvm.internal.z
    public final boolean c(h h0, Object object0, Object object1) {
        __monitor_enter(h0);
        if(h0.b == object0) {
            h0.b = object1;
            __monitor_exit(h0);
            return true;
        }
        __monitor_exit(h0);
        return false;
    }

    @Override  // kotlin.jvm.internal.z
    public final boolean d(h h0, g g0, g g1) {
        __monitor_enter(h0);
        if(h0.d == g0) {
            h0.d = g1;
            __monitor_exit(h0);
            return true;
        }
        __monitor_exit(h0);
        return false;
    }

    @Override  // kotlin.jvm.internal.z
    public final void w(g g0, g g1) {
        g0.b = g1;
    }

    @Override  // kotlin.jvm.internal.z
    public final void x(g g0, Thread thread0) {
        g0.a = thread0;
    }
}


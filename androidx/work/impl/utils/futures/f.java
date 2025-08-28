package androidx.work.impl.utils.futures;

import com.bumptech.glide.h;

public final class f extends h {
    @Override  // com.bumptech.glide.h
    public final void V(g g0, g g1) {
        g0.b = g1;
    }

    @Override  // com.bumptech.glide.h
    public final void X(g g0, Thread thread0) {
        g0.a = thread0;
    }

    @Override  // com.bumptech.glide.h
    public final boolean g(androidx.work.impl.utils.futures.h h0, c c0, c c1) {
        __monitor_enter(h0);
        if(h0.c == c0) {
            h0.c = c1;
            __monitor_exit(h0);
            return true;
        }
        __monitor_exit(h0);
        return false;
    }

    @Override  // com.bumptech.glide.h
    public final boolean i(androidx.work.impl.utils.futures.h h0, Object object0, Object object1) {
        __monitor_enter(h0);
        if(h0.b == object0) {
            h0.b = object1;
            __monitor_exit(h0);
            return true;
        }
        __monitor_exit(h0);
        return false;
    }

    @Override  // com.bumptech.glide.h
    public final boolean k(androidx.work.impl.utils.futures.h h0, g g0, g g1) {
        __monitor_enter(h0);
        if(h0.d == g0) {
            h0.d = g1;
            __monitor_exit(h0);
            return true;
        }
        __monitor_exit(h0);
        return false;
    }
}


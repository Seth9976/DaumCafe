package com.google.common.util.concurrent;

import com.bumptech.glide.h;

public final class i extends h {
    @Override  // com.bumptech.glide.h
    public final void W(q q0, q q1) {
        q0.b = q1;
    }

    @Override  // com.bumptech.glide.h
    public final void Y(q q0, Thread thread0) {
        q0.a = thread0;
    }

    @Override  // com.bumptech.glide.h
    public final boolean h(r r0, f f0, f f1) {
        __monitor_enter(r0);
        if(r0.c == f0) {
            r0.c = f1;
            __monitor_exit(r0);
            return true;
        }
        __monitor_exit(r0);
        return false;
    }

    @Override  // com.bumptech.glide.h
    public final boolean j(r r0, Object object0, Object object1) {
        __monitor_enter(r0);
        if(r0.b == object0) {
            r0.b = object1;
            __monitor_exit(r0);
            return true;
        }
        __monitor_exit(r0);
        return false;
    }

    @Override  // com.bumptech.glide.h
    public final boolean l(r r0, q q0, q q1) {
        __monitor_enter(r0);
        if(r0.d == q0) {
            r0.d = q1;
            __monitor_exit(r0);
            return true;
        }
        __monitor_exit(r0);
        return false;
    }

    @Override  // com.bumptech.glide.h
    public final f x(r r0) {
        f f0 = f.d;
        __monitor_enter(r0);
        f f1 = r0.c;
        if(f1 != f0) {
            r0.c = f0;
        }
        __monitor_exit(r0);
        return f1;
    }

    @Override  // com.bumptech.glide.h
    public final q y(r r0) {
        q q0 = q.c;
        __monitor_enter(r0);
        q q1 = r0.d;
        if(q1 != q0) {
            r0.d = q0;
        }
        __monitor_exit(r0);
        return q1;
    }
}


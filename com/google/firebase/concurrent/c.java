package com.google.firebase.concurrent;

import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

public final class c implements h {
    public final int b;
    public final e c;
    public final Runnable d;
    public final long e;
    public final long f;
    public final TimeUnit g;

    public c(e e0, Runnable runnable0, long v, long v1, TimeUnit timeUnit0, int v2) {
        this.b = v2;
        this.c = e0;
        this.d = runnable0;
        this.e = v;
        this.f = v1;
        this.g = timeUnit0;
        super();
    }

    @Override  // com.google.firebase.concurrent.h
    public final ScheduledFuture addCompleter(g g0) {
        if(this.b != 0) {
            this.c.getClass();
            d d0 = new d(this.c, this.d, g0, 2);
            return this.c.c.scheduleWithFixedDelay(d0, this.e, this.f, this.g);
        }
        this.c.getClass();
        d d1 = new d(this.c, this.d, g0, 0);
        return this.c.c.scheduleAtFixedRate(d1, this.e, this.f, this.g);
    }
}


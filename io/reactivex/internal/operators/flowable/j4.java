package io.reactivex.internal.operators.flowable;

import io.reactivex.subscribers.d;
import java.util.concurrent.TimeUnit;
import oe.c;
import v7.L;
import v7.M;
import v7.j;

public final class j4 extends a {
    public final long d;
    public final long e;
    public final TimeUnit f;
    public final M g;
    public final long h;
    public final int i;
    public final boolean j;

    public j4(j j0, long v, long v1, TimeUnit timeUnit0, M m0, long v2, int v3, boolean z) {
        super(j0);
        this.d = v;
        this.e = v1;
        this.f = timeUnit0;
        this.g = m0;
        this.h = v2;
        this.i = v3;
        this.j = z;
    }

    @Override  // v7.j
    public final void subscribeActual(c c0) {
        d d0 = new d(c0);
        long v = this.d;
        long v1 = this.e;
        j j0 = this.c;
        if(Long.compare(v, v1) == 0) {
            long v2 = this.h;
            if(v2 == 0x7FFFFFFFFFFFFFFFL) {
                j0.subscribe(new f4(d0, v, this.f, this.g, this.i));
                return;
            }
            j0.subscribe(new e4(d0, v, this.f, this.g, this.i, v2, this.j));
            return;
        }
        L l0 = this.g.createWorker();
        j0.subscribe(new i4(d0, v, v1, this.f, l0, this.i));
    }
}


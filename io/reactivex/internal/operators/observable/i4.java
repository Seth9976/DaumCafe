package io.reactivex.internal.operators.observable;

import io.reactivex.observers.g;
import java.util.concurrent.TimeUnit;
import v7.F;
import v7.H;
import v7.L;
import v7.M;

public final class i4 extends a {
    public final long c;
    public final long d;
    public final TimeUnit e;
    public final M f;
    public final long g;
    public final int h;
    public final boolean i;

    public i4(F f0, long v, long v1, TimeUnit timeUnit0, M m0, long v2, int v3, boolean z) {
        super(f0);
        this.c = v;
        this.d = v1;
        this.e = timeUnit0;
        this.f = m0;
        this.g = v2;
        this.h = v3;
        this.i = z;
    }

    @Override  // v7.A
    public void subscribeActual(H h0) {
        g g0 = new g(h0);
        long v = this.c;
        long v1 = this.d;
        F f0 = this.b;
        if(Long.compare(v, v1) == 0) {
            long v2 = this.g;
            if(v2 == 0x7FFFFFFFFFFFFFFFL) {
                f0.subscribe(new e4(g0, v, this.e, this.f, this.h));
                return;
            }
            f0.subscribe(new d4(g0, v, this.e, this.f, this.h, v2, this.i));
            return;
        }
        L l0 = this.f.createWorker();
        f0.subscribe(new h4(g0, v, v1, this.e, l0, this.h));
    }
}


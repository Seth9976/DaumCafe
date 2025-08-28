package io.reactivex.internal.operators.observable;

import java.util.concurrent.TimeUnit;
import v7.F;
import v7.H;
import v7.M;

public final class u3 extends a {
    public final long c;
    public final long d;
    public final TimeUnit e;
    public final M f;
    public final int g;
    public final boolean h;

    public u3(F f0, long v, long v1, TimeUnit timeUnit0, M m0, int v2, boolean z) {
        super(f0);
        this.c = v;
        this.d = v1;
        this.e = timeUnit0;
        this.f = m0;
        this.g = v2;
        this.h = z;
    }

    @Override  // v7.A
    public void subscribeActual(H h0) {
        ObservableTakeLastTimed.TakeLastTimedObserver observableTakeLastTimed$TakeLastTimedObserver0 = new ObservableTakeLastTimed.TakeLastTimedObserver(h0, this.c, this.d, this.e, this.f, this.g, this.h);
        this.b.subscribe(observableTakeLastTimed$TakeLastTimedObserver0);
    }
}


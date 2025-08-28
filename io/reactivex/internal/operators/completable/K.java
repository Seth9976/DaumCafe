package io.reactivex.internal.operators.completable;

import java.util.concurrent.TimeUnit;
import v7.M;
import v7.a;
import v7.d;
import v7.g;

public final class k extends a {
    public final g b;
    public final long c;
    public final TimeUnit d;
    public final M e;
    public final boolean f;

    public k(g g0, long v, TimeUnit timeUnit0, M m0, boolean z) {
        super();
        this.b = g0;
        this.c = v;
        this.d = timeUnit0;
        this.e = m0;
        this.f = z;
    }

    @Override  // v7.a
    public final void subscribeActual(d d0) {
        CompletableDelay.Delay completableDelay$Delay0 = new CompletableDelay.Delay(d0, this.c, this.d, this.e, this.f);
        this.b.subscribe(completableDelay$Delay0);
    }
}


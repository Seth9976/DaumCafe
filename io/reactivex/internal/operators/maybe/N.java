package io.reactivex.internal.operators.maybe;

import java.util.concurrent.TimeUnit;
import v7.M;
import v7.q;
import v7.t;
import v7.w;

public final class n extends a {
    public final long c;
    public final TimeUnit d;
    public final M e;

    public n(w w0, long v, TimeUnit timeUnit0, M m0) {
        super(w0);
        this.c = v;
        this.d = timeUnit0;
        this.e = m0;
    }

    @Override  // v7.q
    public final void subscribeActual(t t0) {
        MaybeDelay.DelayMaybeObserver maybeDelay$DelayMaybeObserver0 = new MaybeDelay.DelayMaybeObserver(t0, this.c, this.d, this.e);
        ((q)this.b).subscribe(maybeDelay$DelayMaybeObserver0);
    }
}


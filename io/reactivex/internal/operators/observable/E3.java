package io.reactivex.internal.operators.observable;

import java.util.concurrent.TimeUnit;
import v7.F;
import v7.H;
import v7.M;

public final class e3 extends a {
    public final long c;
    public final TimeUnit d;
    public final M e;
    public final int f;
    public final boolean g;

    public e3(F f0, long v, TimeUnit timeUnit0, M m0, int v1, boolean z) {
        super(f0);
        this.c = v;
        this.d = timeUnit0;
        this.e = m0;
        this.f = v1;
        this.g = z;
    }

    @Override  // v7.A
    public void subscribeActual(H h0) {
        ObservableSkipLastTimed.SkipLastTimedObserver observableSkipLastTimed$SkipLastTimedObserver0 = new ObservableSkipLastTimed.SkipLastTimedObserver(h0, this.c, this.d, this.e, this.f, this.g);
        this.b.subscribe(observableSkipLastTimed$SkipLastTimedObserver0);
    }
}


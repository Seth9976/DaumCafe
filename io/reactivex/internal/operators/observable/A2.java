package io.reactivex.internal.operators.observable;

import io.reactivex.internal.schedulers.L;
import v7.F;
import v7.H;
import v7.M;

public final class a2 extends a {
    public final M c;
    public final boolean d;
    public final int e;

    public a2(F f0, M m0, boolean z, int v) {
        super(f0);
        this.c = m0;
        this.d = z;
        this.e = v;
    }

    @Override  // v7.A
    public final void subscribeActual(H h0) {
        M m0 = this.c;
        F f0 = this.b;
        if(m0 instanceof L) {
            f0.subscribe(h0);
            return;
        }
        f0.subscribe(new ObservableObserveOn.ObserveOnObserver(h0, m0.createWorker(), this.d, this.e));
    }
}


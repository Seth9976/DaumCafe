package io.reactivex.internal.operators.observable;

import A7.o;
import v7.F;
import v7.H;

public final class i1 extends a {
    public final o c;
    public final o d;
    public final int e;
    public final boolean f;

    public i1(F f0, o o0, o o1, int v, boolean z) {
        super(f0);
        this.c = o0;
        this.d = o1;
        this.e = v;
        this.f = z;
    }

    @Override  // v7.A
    public void subscribeActual(H h0) {
        ObservableGroupBy.GroupByObserver observableGroupBy$GroupByObserver0 = new ObservableGroupBy.GroupByObserver(h0, this.c, this.d, this.e, this.f);
        this.b.subscribe(observableGroupBy$GroupByObserver0);
    }
}


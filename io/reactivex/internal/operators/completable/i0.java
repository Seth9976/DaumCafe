package io.reactivex.internal.operators.completable;

import java.util.concurrent.Callable;
import v7.N;
import v7.Q;
import v7.g;

public final class i0 extends N {
    public final g b;
    public final Callable c;
    public final Object d;

    public i0(g g0, Callable callable0, Object object0) {
        super();
        this.b = g0;
        this.d = object0;
        this.c = callable0;
    }

    @Override  // v7.N
    public final void subscribeActual(Q q0) {
        h0 h00 = new h0(this, q0);
        this.b.subscribe(h00);
    }
}


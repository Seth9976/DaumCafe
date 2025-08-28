package io.reactivex.internal.operators.maybe;

import A7.g;
import v7.q;
import v7.t;
import v7.w;

public final class x extends a {
    public final g c;

    public x(w w0, g g0) {
        super(w0);
        this.c = g0;
    }

    @Override  // v7.q
    public final void subscribeActual(t t0) {
        io.reactivex.internal.operators.maybe.w w0 = new io.reactivex.internal.operators.maybe.w(t0, this.c);
        ((q)this.b).subscribe(w0);
    }
}


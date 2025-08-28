package io.reactivex.internal.operators.maybe;

import A7.o;
import v7.q;
import v7.t;
import v7.w;

public final class v0 extends a {
    public final o c;

    public v0(w w0, o o0) {
        super(w0);
        this.c = o0;
    }

    @Override  // v7.q
    public final void subscribeActual(t t0) {
        u0 u00 = new u0(t0, this.c);
        ((q)this.b).subscribe(u00);
    }
}


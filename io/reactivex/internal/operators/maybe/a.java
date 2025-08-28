package io.reactivex.internal.operators.maybe;

import A7.b;
import v7.q;
import v7.t;
import v7.w;

public final class A extends a {
    public final b c;

    public A(w w0, b b0) {
        super(w0);
        this.c = b0;
    }

    @Override  // v7.q
    public final void subscribeActual(t t0) {
        z z0 = new z(t0, this.c);
        ((q)this.b).subscribe(z0);
    }
}


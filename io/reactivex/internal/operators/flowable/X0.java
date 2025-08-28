package io.reactivex.internal.operators.flowable;

import A7.d;
import A7.o;
import oe.c;
import v7.j;

public final class x0 extends a {
    public final o d;
    public final d e;

    public x0(j j0, o o0, d d0) {
        super(j0);
        this.d = o0;
        this.e = d0;
    }

    @Override  // v7.j
    public final void subscribeActual(c c0) {
        d d0 = this.e;
        o o0 = this.d;
        j j0 = this.c;
        if(c0 instanceof C7.a) {
            j0.subscribe(new v0(((C7.a)c0), o0, d0));
            return;
        }
        j0.subscribe(new w0(c0, o0, d0));
    }
}


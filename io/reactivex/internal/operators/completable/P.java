package io.reactivex.internal.operators.completable;

import v7.a;
import v7.d;
import v7.g;

public final class p extends a {
    public final g b;
    public final A7.a c;

    public p(g g0, A7.a a0) {
        super();
        this.b = g0;
        this.c = a0;
    }

    @Override  // v7.a
    public final void subscribeActual(d d0) {
        CompletableDoFinally.DoFinallyObserver completableDoFinally$DoFinallyObserver0 = new CompletableDoFinally.DoFinallyObserver(d0, this.c);
        this.b.subscribe(completableDoFinally$DoFinallyObserver0);
    }
}


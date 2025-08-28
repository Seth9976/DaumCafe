package io.reactivex.internal.operators.maybe;

import v7.q;
import v7.t;
import v7.w;

public final class y extends a {
    public final A7.a c;

    public y(w w0, A7.a a0) {
        super(w0);
        this.c = a0;
    }

    @Override  // v7.q
    public final void subscribeActual(t t0) {
        MaybeDoFinally.DoFinallyObserver maybeDoFinally$DoFinallyObserver0 = new MaybeDoFinally.DoFinallyObserver(t0, this.c);
        ((q)this.b).subscribe(maybeDoFinally$DoFinallyObserver0);
    }
}


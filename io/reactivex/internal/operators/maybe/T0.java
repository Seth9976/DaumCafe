package io.reactivex.internal.operators.maybe;

import io.reactivex.exceptions.c;
import io.reactivex.internal.disposables.EmptyDisposable;
import v7.t;
import v7.v;
import v7.w;

public final class t0 extends a {
    public t0(w w0, v v0) {
        super(w0);
    }

    @Override  // v7.q
    public final void subscribeActual(t t0) {
        try {
            throw null;
        }
        catch(Throwable throwable0) {
            c.throwIfFatal(throwable0);
            EmptyDisposable.error(throwable0, t0);
        }
    }
}


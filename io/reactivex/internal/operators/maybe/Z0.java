package io.reactivex.internal.operators.maybe;

import io.reactivex.internal.disposables.EmptyDisposable;
import v7.q;
import v7.t;

public final class z0 extends q {
    public static final z0 INSTANCE;

    static {
        z0.INSTANCE = new z0();
    }

    public z0() {
        super();
    }

    @Override  // v7.q
    public final void subscribeActual(t t0) {
        t0.onSubscribe(EmptyDisposable.NEVER);
    }
}


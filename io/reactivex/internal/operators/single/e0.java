package io.reactivex.internal.operators.single;

import io.reactivex.disposables.c;
import v7.N;
import v7.Q;

public final class e0 extends N {
    public final Object b;

    public e0(Object object0) {
        super();
        this.b = object0;
    }

    @Override  // v7.N
    public final void subscribeActual(Q q0) {
        q0.onSubscribe(c.disposed());
        q0.onSuccess(this.b);
    }
}


package io.reactivex.internal.operators.maybe;

import C7.m;
import io.reactivex.disposables.c;
import v7.q;
import v7.t;

public final class s0 extends q implements m {
    public final Object b;

    public s0(Object object0) {
        super();
        this.b = object0;
    }

    @Override  // C7.m
    public Object call() {
        return this.b;
    }

    @Override  // v7.q
    public final void subscribeActual(t t0) {
        t0.onSubscribe(c.disposed());
        t0.onSuccess(this.b);
    }
}


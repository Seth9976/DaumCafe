package io.reactivex.internal.operators.observable;

import D7.a;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import v7.A;
import v7.M;

public final class s1 implements Callable {
    public final A b;
    public final int c;
    public final long d;
    public final TimeUnit e;
    public final M f;

    public s1(A a0, int v, long v1, TimeUnit timeUnit0, M m0) {
        super();
        this.b = a0;
        this.c = v;
        this.d = v1;
        this.e = timeUnit0;
        this.f = m0;
    }

    public a call() {
        return this.b.replay(this.c, this.d, this.e, this.f);
    }

    @Override
    public Object call() {
        return this.call();
    }
}


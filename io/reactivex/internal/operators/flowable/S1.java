package io.reactivex.internal.operators.flowable;

import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import v7.M;
import v7.j;
import z7.a;

public final class s1 implements Callable {
    public final j b;
    public final int c;
    public final long d;
    public final TimeUnit e;
    public final M f;

    public s1(j j0, int v, long v1, TimeUnit timeUnit0, M m0) {
        super();
        this.b = j0;
        this.c = v;
        this.d = v1;
        this.e = timeUnit0;
        this.f = m0;
    }

    @Override
    public Object call() {
        return this.call();
    }

    public a call() {
        return this.b.replay(this.c, this.d, this.e, this.f);
    }
}


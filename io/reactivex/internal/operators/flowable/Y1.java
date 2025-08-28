package io.reactivex.internal.operators.flowable;

import A7.o;
import io.reactivex.internal.functions.N;
import oe.b;
import v7.M;
import v7.j;

public final class y1 implements o {
    public final o b;
    public final M c;

    public y1(o o0, M m0) {
        super();
        this.b = o0;
        this.c = m0;
    }

    @Override  // A7.o
    public Object apply(Object object0) {
        return this.apply(((j)object0));
    }

    public b apply(j j0) {
        return j.fromPublisher(((b)N.requireNonNull(this.b.apply(j0), "The selector returned a null Publisher"))).observeOn(this.c);
    }
}


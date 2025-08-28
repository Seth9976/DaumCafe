package io.reactivex.internal.operators.flowable;

import A7.o;
import io.reactivex.internal.functions.L;
import io.reactivex.internal.functions.N;
import oe.b;

public final class w1 implements o {
    public final o b;

    public w1(o o0) {
        super();
        this.b = o0;
    }

    @Override  // A7.o
    public Object apply(Object object0) {
        return this.apply(object0);
    }

    public b apply(Object object0) {
        return new w3(((b)N.requireNonNull(this.b.apply(object0), "The itemDelay returned a null Publisher")), 1L).map(L.justFunction(object0)).defaultIfEmpty(object0);
    }
}


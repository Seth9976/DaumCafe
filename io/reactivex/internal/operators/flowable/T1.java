package io.reactivex.internal.operators.flowable;

import A7.o;
import io.reactivex.internal.functions.N;
import oe.b;

public final class t1 implements o {
    public final o b;

    public t1(o o0) {
        super();
        this.b = o0;
    }

    @Override  // A7.o
    public Object apply(Object object0) {
        return this.apply(object0);
    }

    public b apply(Object object0) {
        return new b1(((Iterable)N.requireNonNull(this.b.apply(object0), "The mapper returned a null Iterable")));
    }
}


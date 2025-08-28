package io.reactivex.internal.operators.observable;

import A7.o;
import io.reactivex.internal.functions.L;
import io.reactivex.internal.functions.N;
import v7.F;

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

    public F apply(Object object0) {
        return new q3(((F)N.requireNonNull(this.b.apply(object0), "The itemDelay returned a null ObservableSource")), 1L).map(L.justFunction(object0)).defaultIfEmpty(object0);
    }
}


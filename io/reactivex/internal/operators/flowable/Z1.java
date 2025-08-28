package io.reactivex.internal.operators.flowable;

import A7.b;
import A7.c;
import v7.i;

public final class z1 implements c {
    public final b b;

    public z1(b b0) {
        super();
        this.b = b0;
    }

    @Override  // A7.c
    public Object apply(Object object0, Object object1) {
        return this.apply(object0, ((i)object1));
    }

    public Object apply(Object object0, i i0) {
        this.b.accept(object0, i0);
        return object0;
    }
}


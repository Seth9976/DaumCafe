package io.reactivex.internal.operators.maybe;

import A7.o;
import io.reactivex.internal.functions.N;

public final class b1 implements o {
    public final c1 b;

    public b1(c1 c10) {
        super();
        this.b = c10;
    }

    @Override  // A7.o
    public Object apply(Object object0) {
        return N.requireNonNull(this.b.c.apply(new Object[]{object0}), "The zipper returned a null value");
    }
}


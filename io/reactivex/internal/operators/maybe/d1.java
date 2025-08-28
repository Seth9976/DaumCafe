package io.reactivex.internal.operators.maybe;

import A7.o;
import io.reactivex.internal.functions.N;

public final class d1 implements o {
    public final e1 b;

    public d1(e1 e10) {
        super();
        this.b = e10;
    }

    @Override  // A7.o
    public Object apply(Object object0) {
        return N.requireNonNull(this.b.c.apply(new Object[]{object0}), "The zipper returned a null value");
    }
}


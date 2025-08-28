package io.reactivex.internal.operators.flowable;

import A7.c;
import A7.o;
import io.reactivex.internal.functions.N;
import oe.b;

public final class v1 implements o {
    public final c b;
    public final o c;

    public v1(o o0, c c0) {
        super();
        this.b = c0;
        this.c = o0;
    }

    @Override  // A7.o
    public Object apply(Object object0) {
        return this.apply(object0);
    }

    public b apply(Object object0) {
        return new V1(((b)N.requireNonNull(this.c.apply(object0), "The mapper returned a null Publisher")), new u1(object0, this.b));
    }
}


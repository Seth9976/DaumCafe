package io.reactivex.internal.operators.observable;

import A7.o;
import io.reactivex.internal.functions.N;

public final class l4 implements o {
    public final m4 b;

    public l4(m4 m40) {
        super();
        this.b = m40;
    }

    @Override  // A7.o
    public Object apply(Object object0) {
        return N.requireNonNull(this.b.e.apply(new Object[]{object0}), "The combiner returned a null value");
    }
}


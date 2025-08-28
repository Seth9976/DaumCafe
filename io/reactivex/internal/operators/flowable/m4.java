package io.reactivex.internal.operators.flowable;

import A7.o;
import io.reactivex.internal.functions.N;

public final class m4 implements o {
    public final n4 b;

    public m4(n4 n40) {
        super();
        this.b = n40;
    }

    @Override  // A7.o
    public Object apply(Object object0) {
        return N.requireNonNull(this.b.f.apply(new Object[]{object0}), "The combiner returned a null value");
    }
}


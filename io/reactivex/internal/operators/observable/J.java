package io.reactivex.internal.operators.observable;

import java.util.Iterator;
import v7.F;

public final class j implements Iterable {
    public final F b;

    public j(F f0) {
        super();
        this.b = f0;
    }

    @Override
    public Iterator iterator() {
        i i0 = new i();
        return new h(this.b, i0);
    }
}


package io.reactivex.internal.operators.observable;

import java.util.Iterator;
import v7.A;
import v7.F;
import v7.H;

public final class d implements Iterable {
    public final F b;

    public d(F f0) {
        super();
        this.b = f0;
    }

    @Override
    public Iterator iterator() {
        Iterator iterator0 = new c();
        A.wrap(this.b).materialize().subscribe(((H)iterator0));
        return iterator0;
    }
}


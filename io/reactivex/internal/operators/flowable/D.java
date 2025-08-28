package io.reactivex.internal.operators.flowable;

import java.util.Iterator;
import oe.b;
import v7.j;
import v7.o;

public final class d implements Iterable {
    public final b b;

    public d(b b0) {
        super();
        this.b = b0;
    }

    @Override
    public Iterator iterator() {
        Iterator iterator0 = new c();
        j.fromPublisher(this.b).materialize().subscribe(((o)iterator0));
        return iterator0;
    }
}


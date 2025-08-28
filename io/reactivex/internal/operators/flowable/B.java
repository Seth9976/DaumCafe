package io.reactivex.internal.operators.flowable;

import java.util.Iterator;
import v7.j;
import v7.o;

public final class b implements Iterable {
    public final j b;
    public final int c;

    public b(j j0, int v) {
        super();
        this.b = j0;
        this.c = v;
    }

    @Override
    public Iterator iterator() {
        Iterator iterator0 = new BlockingFlowableIterable.BlockingFlowableIterator(this.c);
        this.b.subscribe(((o)iterator0));
        return iterator0;
    }
}


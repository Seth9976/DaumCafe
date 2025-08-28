package io.reactivex.internal.operators.observable;

import java.util.Iterator;
import v7.F;
import v7.H;

public final class b implements Iterable {
    public final F b;
    public final int c;

    public b(F f0, int v) {
        super();
        this.b = f0;
        this.c = v;
    }

    @Override
    public Iterator iterator() {
        Iterator iterator0 = new BlockingObservableIterable.BlockingObservableIterator(this.c);
        this.b.subscribe(((H)iterator0));
        return iterator0;
    }
}


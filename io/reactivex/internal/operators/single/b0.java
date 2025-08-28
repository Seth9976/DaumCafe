package io.reactivex.internal.operators.single;

import java.util.Iterator;

public final class b0 implements Iterable {
    public final Iterable b;

    public b0(Iterable iterable0) {
        super();
        this.b = iterable0;
    }

    @Override
    public Iterator iterator() {
        return new c0(this.b.iterator());
    }
}


package com.google.android.gms.internal.measurement;

import java.util.Iterator;

public final class c5 implements Iterator {
    public final Iterator b;

    public c5(a5 a50) {
        super();
        this.b = a50.b.iterator();
    }

    @Override
    public final boolean hasNext() {
        return this.b.hasNext();
    }

    @Override
    public final Object next() {
        return this.b.next();
    }

    @Override
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}


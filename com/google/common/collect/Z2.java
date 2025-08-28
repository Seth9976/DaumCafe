package com.google.common.collect;

import java.util.Iterator;

public final class z2 extends m1 {
    public final Iterable c;
    public final int d;

    public z2(Iterable iterable0, int v) {
        this.c = iterable0;
        this.d = v;
        super();
    }

    @Override
    public Iterator iterator() {
        return S2.limit(this.c.iterator(), this.d);
    }
}


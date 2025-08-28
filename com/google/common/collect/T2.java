package com.google.common.collect;

import java.util.Iterator;

public final class t2 extends m1 {
    public final Iterable c;
    public final int d;

    public t2(Iterable iterable0, int v) {
        this.c = iterable0;
        this.d = v;
        super();
    }

    @Override
    public Iterator iterator() {
        return S2.partition(this.c.iterator(), this.d);
    }
}


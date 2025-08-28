package com.google.common.collect;

import java.util.Iterator;

public final class i1 extends m1 {
    public final Iterable c;

    public i1(Iterable iterable0, Iterable iterable1) {
        this.c = iterable1;
        super(iterable0);
    }

    @Override
    public Iterator iterator() {
        return this.c.iterator();
    }
}


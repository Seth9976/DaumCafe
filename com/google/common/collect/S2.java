package com.google.common.collect;

import java.util.Iterator;

public final class s2 extends m1 {
    public final Iterable c;

    public s2(Iterable iterable0) {
        this.c = iterable0;
        super();
    }

    @Override
    public Iterator iterator() {
        return S2.cycle(this.c);
    }

    @Override  // com.google.common.collect.m1
    public String toString() {
        return this.c.toString() + " (cycled)";
    }
}


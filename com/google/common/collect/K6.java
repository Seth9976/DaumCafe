package com.google.common.collect;

import java.util.NoSuchElementException;

public final class k6 extends x7 {
    public final ImmutableList b;
    public int c;

    public k6(l6 l60) {
        super();
        this.b = l60.b.keySet().asList();
        this.c = l60.c;
    }

    @Override
    public boolean hasNext() {
        return this.c != 0;
    }

    @Override
    public Object next() {
        int v = Integer.numberOfTrailingZeros(this.c);
        if(v == 0x20) {
            throw new NoSuchElementException();
        }
        this.c &= ~(1 << v);
        return this.b.get(v);
    }
}


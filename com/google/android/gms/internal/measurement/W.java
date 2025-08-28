package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.NoSuchElementException;

public final class w implements Iterator {
    public int b;
    public final t c;

    public w(t t0) {
        super();
        this.c = t0;
        this.b = 0;
    }

    @Override
    public final boolean hasNext() {
        return this.b < this.c.b.length();
    }

    @Override
    public final Object next() {
        if(this.b >= this.c.b.length()) {
            throw new NoSuchElementException();
        }
        int v = this.b;
        this.b = v + 1;
        return new t(String.valueOf(v));
    }
}


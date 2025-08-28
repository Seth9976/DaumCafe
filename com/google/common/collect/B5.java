package com.google.common.collect;

import java.util.Iterator;
import java.util.NoSuchElementException;

public final class b5 implements Iterator {
    public int b;
    public final c5 c;

    public b5(c5 c50) {
        super();
        this.c = c50;
    }

    @Override
    public boolean hasNext() {
        return this.b == 0 && this.c.c.map.containsKey(this.c.b);
    }

    @Override
    public Object next() {
        if(!this.hasNext()) {
            throw new NoSuchElementException();
        }
        ++this.b;
        return this.c.c.map.get(this.c.b);
    }

    @Override
    public void remove() {
        V6.i(this.b == 1);
        this.b = -1;
        this.c.c.map.remove(this.c.b);
    }
}


package com.google.common.base;

import java.util.Iterator;

public final class L implements Iterator {
    public final Iterator b;
    public final M c;

    public L(M m0) {
        super();
        this.c = m0;
        this.b = m0.b.iterator();
    }

    @Override
    public boolean hasNext() {
        return this.b.hasNext();
    }

    @Override
    public Object next() {
        Object object0 = this.b.next();
        return this.c.c.convert(object0);
    }

    @Override
    public void remove() {
        this.b.remove();
    }
}


package com.google.common.collect;

import java.util.Iterator;

public final class x2 implements Iterator {
    public boolean b;
    public final Iterator c;

    public x2(Iterator iterator0) {
        super();
        this.c = iterator0;
        this.b = true;
    }

    @Override
    public boolean hasNext() {
        return this.c.hasNext();
    }

    @Override
    public Object next() {
        Object object0 = this.c.next();
        this.b = false;
        return object0;
    }

    @Override
    public void remove() {
        V6.i(!this.b);
        this.c.remove();
    }
}


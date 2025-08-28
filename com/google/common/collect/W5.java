package com.google.common.collect;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;

public final class w5 implements Iterator {
    public final j5 b;
    public final Iterator c;
    public i5 d;
    public int e;
    public int f;
    public boolean g;

    public w5(j5 j50, Iterator iterator0) {
        super();
        this.b = j50;
        this.c = iterator0;
    }

    @Override
    public boolean hasNext() {
        return this.e > 0 || this.c.hasNext();
    }

    @Override
    public Object next() {
        if(!this.hasNext()) {
            throw new NoSuchElementException();
        }
        if(this.e == 0) {
            Object object0 = this.c.next();
            this.d = (i5)object0;
            int v = ((i5)object0).getCount();
            this.e = v;
            this.f = v;
        }
        --this.e;
        this.g = true;
        i5 i50 = this.d;
        Objects.requireNonNull(i50);
        return i50.getElement();
    }

    @Override
    public void remove() {
        V6.i(this.g);
        if(this.f == 1) {
            this.c.remove();
        }
        else {
            i5 i50 = this.d;
            Objects.requireNonNull(i50);
            Object object0 = i50.getElement();
            this.b.remove(object0);
        }
        --this.f;
        this.g = false;
    }
}


package com.google.common.collect;

import com.google.common.base.j0;
import java.util.ListIterator;
import java.util.NoSuchElementException;

public final class m3 implements ListIterator {
    public boolean b;
    public final ListIterator c;
    public final n3 d;

    public m3(n3 n30, ListIterator listIterator0) {
        super();
        this.d = n30;
        this.c = listIterator0;
    }

    @Override
    public void add(Object object0) {
        this.c.add(object0);
        this.c.previous();
        this.b = false;
    }

    @Override
    public boolean hasNext() {
        return this.c.hasPrevious();
    }

    @Override
    public boolean hasPrevious() {
        return this.c.hasNext();
    }

    @Override
    public Object next() {
        if(!this.hasNext()) {
            throw new NoSuchElementException();
        }
        this.b = true;
        return this.c.previous();
    }

    @Override
    public int nextIndex() {
        int v = this.c.nextIndex();
        int v1 = this.d.size();
        j0.checkPositionIndex(v, v1);
        return v1 - v;
    }

    @Override
    public Object previous() {
        if(!this.hasPrevious()) {
            throw new NoSuchElementException();
        }
        this.b = true;
        return this.c.next();
    }

    @Override
    public int previousIndex() {
        return this.nextIndex() - 1;
    }

    @Override
    public void remove() {
        V6.i(this.b);
        this.c.remove();
        this.b = false;
    }

    @Override
    public void set(Object object0) {
        j0.checkState(this.b);
        this.c.set(object0);
    }
}


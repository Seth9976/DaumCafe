package com.google.common.collect;

import com.google.common.base.j0;
import java.util.NoSuchElementException;

public abstract class f extends y7 {
    public final int b;
    public int c;

    public f(int v, int v1) {
        super();
        j0.checkPositionIndex(v1, v);
        this.b = v;
        this.c = v1;
    }

    public abstract Object get(int arg1);

    @Override
    public final boolean hasNext() {
        return this.c < this.b;
    }

    @Override
    public final boolean hasPrevious() {
        return this.c > 0;
    }

    @Override
    public final Object next() {
        if(!this.hasNext()) {
            throw new NoSuchElementException();
        }
        int v = this.c;
        this.c = v + 1;
        return this.get(v);
    }

    @Override
    public final int nextIndex() {
        return this.c;
    }

    @Override
    public final Object previous() {
        if(!this.hasPrevious()) {
            throw new NoSuchElementException();
        }
        int v = this.c - 1;
        this.c = v;
        return this.get(v);
    }

    @Override
    public final int previousIndex() {
        return this.c - 1;
    }
}


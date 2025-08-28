package com.google.android.gms.internal.common;

import java.util.NoSuchElementException;

public abstract class n extends f {
    public final int b;
    public int c;

    public n(int v, int v1) {
        super();
        l.zzb(v1, v, "index");
        this.b = v;
        this.c = v1;
    }

    public abstract Object a(int arg1);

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
        return this.a(v);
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
        return this.a(v);
    }

    @Override
    public final int previousIndex() {
        return this.c - 1;
    }
}


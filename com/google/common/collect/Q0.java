package com.google.common.collect;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

public abstract class q0 implements Iterator {
    public int b;
    public int c;
    public int d;
    public final CompactHashMap e;

    public q0(CompactHashMap compactHashMap0) {
        super();
        this.e = compactHashMap0;
        this.b = compactHashMap0.metadata;
        this.c = compactHashMap0.firstEntryIndex();
        this.d = -1;
    }

    public abstract Object a(int arg1);

    @Override
    public boolean hasNext() {
        return this.c >= 0;
    }

    @Override
    public Object next() {
        CompactHashMap compactHashMap0 = this.e;
        if(compactHashMap0.metadata != this.b) {
            throw new ConcurrentModificationException();
        }
        if(!this.hasNext()) {
            throw new NoSuchElementException();
        }
        this.d = this.c;
        Object object0 = this.a(this.c);
        this.c = compactHashMap0.getSuccessor(this.c);
        return object0;
    }

    @Override
    public void remove() {
        CompactHashMap compactHashMap0 = this.e;
        if(compactHashMap0.metadata != this.b) {
            throw new ConcurrentModificationException();
        }
        V6.i(this.d >= 0);
        this.b += 0x20;
        compactHashMap0.remove(compactHashMap0.key(this.d));
        this.c = compactHashMap0.adjustAfterRemove(this.c, this.d);
        this.d = -1;
    }
}


package com.google.common.collect;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

public final class u0 implements Iterator {
    public int b;
    public int c;
    public int d;
    public final CompactHashSet e;

    public u0(CompactHashSet compactHashSet0) {
        super();
        this.e = compactHashSet0;
        this.b = compactHashSet0.metadata;
        this.c = compactHashSet0.firstEntryIndex();
        this.d = -1;
    }

    @Override
    public boolean hasNext() {
        return this.c >= 0;
    }

    @Override
    public Object next() {
        CompactHashSet compactHashSet0 = this.e;
        if(compactHashSet0.metadata != this.b) {
            throw new ConcurrentModificationException();
        }
        if(!this.hasNext()) {
            throw new NoSuchElementException();
        }
        this.d = this.c;
        Object object0 = compactHashSet0.element(this.c);
        this.c = compactHashSet0.getSuccessor(this.c);
        return object0;
    }

    @Override
    public void remove() {
        CompactHashSet compactHashSet0 = this.e;
        if(compactHashSet0.metadata != this.b) {
            throw new ConcurrentModificationException();
        }
        V6.i(this.d >= 0);
        this.b += 0x20;
        compactHashSet0.remove(compactHashSet0.element(this.d));
        this.c = compactHashSet0.adjustAfterRemove(this.c, this.d);
        this.d = -1;
    }
}


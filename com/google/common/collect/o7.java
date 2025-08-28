package com.google.common.collect;

import com.google.common.base.j0;
import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;

public final class o7 implements Iterator {
    public q7 b;
    public i5 c;
    public final TreeMultiset d;

    public o7(TreeMultiset treeMultiset0) {
        super();
        this.d = treeMultiset0;
        this.b = treeMultiset0.lastNode();
        this.c = null;
    }

    @Override
    public boolean hasNext() {
        if(this.b == null) {
            return false;
        }
        if(this.d.range.tooLow(this.b.a)) {
            this.b = null;
            return false;
        }
        return true;
    }

    public i5 next() {
        if(!this.hasNext()) {
            throw new NoSuchElementException();
        }
        Objects.requireNonNull(this.b);
        i5 i50 = this.d.wrapEntry(this.b);
        this.c = i50;
        q7 q70 = this.b.h;
        Objects.requireNonNull(q70);
        if(q70 == this.d.header) {
            this.b = null;
            return i50;
        }
        q7 q71 = this.b.h;
        Objects.requireNonNull(q71);
        this.b = q71;
        return i50;
    }

    @Override
    public Object next() {
        return this.next();
    }

    @Override
    public void remove() {
        j0.checkState(this.c != null, "no calls to next() since the last call to remove()");
        Object object0 = this.c.getElement();
        this.d.setCount(object0, 0);
        this.c = null;
    }
}


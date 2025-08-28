package com.google.common.collect;

import com.google.common.base.j0;
import java.util.ListIterator;
import java.util.NoSuchElementException;

public final class g3 implements ListIterator {
    public final Object b;
    public int c;
    public e3 d;
    public e3 e;
    public e3 f;
    public final LinkedListMultimap g;

    public g3(LinkedListMultimap linkedListMultimap0, Object object0) {
        super();
        this.g = linkedListMultimap0;
        this.b = object0;
        d3 d30 = (d3)linkedListMultimap0.keyToKeyList.get(object0);
        this.d = d30 == null ? null : d30.a;
    }

    public g3(LinkedListMultimap linkedListMultimap0, Object object0, int v) {
        this.g = linkedListMultimap0;
        super();
        d3 d30 = (d3)linkedListMultimap0.keyToKeyList.get(object0);
        int v1 = d30 == null ? 0 : d30.c;
        j0.checkPositionIndex(v, v1);
        if(v >= v1 / 2) {
            this.f = d30 == null ? null : d30.b;
            this.c = v1;
            while(v < v1) {
                this.previous();
                ++v;
            }
        }
        else {
            this.d = d30 == null ? null : d30.a;
            while(v > 0) {
                this.next();
                --v;
            }
        }
        this.b = object0;
        this.e = null;
    }

    @Override
    public void add(Object object0) {
        this.f = this.g.addNode(this.b, object0, this.d);
        ++this.c;
        this.e = null;
    }

    @Override
    public boolean hasNext() {
        return this.d != null;
    }

    @Override
    public boolean hasPrevious() {
        return this.f != null;
    }

    @Override
    public Object next() {
        e3 e30 = this.d;
        if(e30 == null) {
            throw new NoSuchElementException();
        }
        this.e = e30;
        this.f = e30;
        this.d = e30.f;
        ++this.c;
        return e30.c;
    }

    @Override
    public int nextIndex() {
        return this.c;
    }

    @Override
    public Object previous() {
        e3 e30 = this.f;
        if(e30 == null) {
            throw new NoSuchElementException();
        }
        this.e = e30;
        this.d = e30;
        this.f = e30.g;
        --this.c;
        return e30.c;
    }

    @Override
    public int previousIndex() {
        return this.c - 1;
    }

    @Override
    public void remove() {
        j0.checkState(this.e != null, "no calls to next() since the last call to remove()");
        e3 e30 = this.e;
        if(e30 == this.d) {
            this.d = e30.f;
        }
        else {
            this.f = e30.g;
            --this.c;
        }
        this.g.removeNode(e30);
        this.e = null;
    }

    @Override
    public void set(Object object0) {
        j0.checkState(this.e != null);
        this.e.c = object0;
    }
}


package com.google.common.collect;

import com.google.common.base.j0;
import java.util.ConcurrentModificationException;
import java.util.ListIterator;
import java.util.Map.Entry;
import java.util.NoSuchElementException;

public final class f3 implements ListIterator {
    public int b;
    public e3 c;
    public e3 d;
    public e3 e;
    public int f;
    public final LinkedListMultimap g;

    public f3(LinkedListMultimap linkedListMultimap0, int v) {
        super();
        this.g = linkedListMultimap0;
        this.f = linkedListMultimap0.modCount;
        int v1 = linkedListMultimap0.size();
        j0.checkPositionIndex(v, v1);
        if(v >= v1 / 2) {
            this.e = linkedListMultimap0.tail;
            this.b = v1;
            while(v < v1) {
                this.previous();
                ++v;
            }
        }
        else {
            this.c = linkedListMultimap0.head;
            while(v > 0) {
                this.next();
                --v;
            }
        }
        this.d = null;
    }

    public final void a() {
        if(this.g.modCount != this.f) {
            throw new ConcurrentModificationException();
        }
    }

    @Override
    public void add(Object object0) {
        this.add(((Map.Entry)object0));
    }

    public void add(Map.Entry map$Entry0) {
        throw new UnsupportedOperationException();
    }

    @Override
    public boolean hasNext() {
        this.a();
        return this.c != null;
    }

    @Override
    public boolean hasPrevious() {
        this.a();
        return this.e != null;
    }

    public e3 next() {
        this.a();
        e3 e30 = this.c;
        if(e30 == null) {
            throw new NoSuchElementException();
        }
        this.d = e30;
        this.e = e30;
        this.c = e30.d;
        ++this.b;
        return e30;
    }

    @Override
    public Object next() {
        return this.next();
    }

    @Override
    public int nextIndex() {
        return this.b;
    }

    public e3 previous() {
        this.a();
        e3 e30 = this.e;
        if(e30 == null) {
            throw new NoSuchElementException();
        }
        this.d = e30;
        this.c = e30;
        this.e = e30.e;
        --this.b;
        return e30;
    }

    @Override
    public Object previous() {
        return this.previous();
    }

    @Override
    public int previousIndex() {
        return this.b - 1;
    }

    @Override
    public void remove() {
        this.a();
        j0.checkState(this.d != null, "no calls to next() since the last call to remove()");
        e3 e30 = this.d;
        if(e30 == this.c) {
            this.c = e30.d;
        }
        else {
            this.e = e30.e;
            --this.b;
        }
        this.g.removeNode(e30);
        this.d = null;
        this.f = this.g.modCount;
    }

    @Override
    public void set(Object object0) {
        this.set(((Map.Entry)object0));
    }

    public void set(Map.Entry map$Entry0) {
        throw new UnsupportedOperationException();
    }
}


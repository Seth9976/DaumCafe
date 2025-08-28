package com.google.common.collect;

import com.google.common.base.j0;
import java.util.ConcurrentModificationException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.NoSuchElementException;

public final class c3 implements Iterator {
    public final HashSet b;
    public e3 c;
    public e3 d;
    public int e;
    public final LinkedListMultimap f;

    public c3(LinkedListMultimap linkedListMultimap0) {
        super();
        this.f = linkedListMultimap0;
        this.b = m6.newHashSetWithExpectedSize(linkedListMultimap0.keySet().size());
        this.c = linkedListMultimap0.head;
        this.e = linkedListMultimap0.modCount;
    }

    @Override
    public boolean hasNext() {
        if(this.f.modCount != this.e) {
            throw new ConcurrentModificationException();
        }
        return this.c != null;
    }

    @Override
    public Object next() {
        if(this.f.modCount != this.e) {
            throw new ConcurrentModificationException();
        }
        e3 e30 = this.c;
        if(e30 == null) {
            throw new NoSuchElementException();
        }
        this.d = e30;
        HashSet hashSet0 = this.b;
        hashSet0.add(e30.b);
        do {
            e3 e31 = this.c.d;
            this.c = e31;
        }
        while(e31 != null && !hashSet0.add(e31.b));
        return this.d.b;
    }

    @Override
    public void remove() {
        LinkedListMultimap linkedListMultimap0 = this.f;
        if(linkedListMultimap0.modCount != this.e) {
            throw new ConcurrentModificationException();
        }
        j0.checkState(this.d != null, "no calls to next() since the last call to remove()");
        linkedListMultimap0.removeAllNodes(this.d.b);
        this.d = null;
        this.e = linkedListMultimap0.modCount;
    }
}


package com.airbnb.lottie.parser.moshi;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.NoSuchElementException;

public abstract class k implements Iterator {
    public l b;
    public l c;
    public int d;
    public final LinkedHashTreeMap e;

    public k(LinkedHashTreeMap linkedHashTreeMap0) {
        super();
        this.e = linkedHashTreeMap0;
        this.b = linkedHashTreeMap0.header.e;
        this.c = null;
        this.d = linkedHashTreeMap0.modCount;
    }

    public final l a() {
        l l0 = this.b;
        LinkedHashTreeMap linkedHashTreeMap0 = this.e;
        if(l0 == linkedHashTreeMap0.header) {
            throw new NoSuchElementException();
        }
        if(linkedHashTreeMap0.modCount != this.d) {
            throw new ConcurrentModificationException();
        }
        this.b = l0.e;
        this.c = l0;
        return l0;
    }

    @Override
    public final boolean hasNext() {
        return this.b != this.e.header;
    }

    @Override
    public final void remove() {
        l l0 = this.c;
        if(l0 == null) {
            throw new IllegalStateException();
        }
        this.e.removeInternal(l0, true);
        this.c = null;
        this.d = this.e.modCount;
    }
}


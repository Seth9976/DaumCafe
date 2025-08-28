package com.google.common.collect;

import java.util.List;
import java.util.ListIterator;

public final class w extends u implements ListIterator {
    public final x e;

    public w(x x0) {
        this.e = x0;
        super(x0);
    }

    public w(x x0, int v) {
        this.e = x0;
        super(x0, ((List)x0.c).listIterator(v));
    }

    @Override
    public void add(Object object0) {
        x x0 = this.e;
        this.b().add(object0);
        AbstractMapBasedMultimap.access$208(x0.g);
        if(x0.isEmpty()) {
            x0.a();
        }
    }

    public final ListIterator b() {
        this.a();
        return (ListIterator)this.b;
    }

    @Override
    public boolean hasPrevious() {
        return this.b().hasPrevious();
    }

    @Override
    public int nextIndex() {
        return this.b().nextIndex();
    }

    @Override
    public Object previous() {
        return this.b().previous();
    }

    @Override
    public int previousIndex() {
        return this.b().previousIndex();
    }

    @Override
    public void set(Object object0) {
        this.b().set(object0);
    }
}


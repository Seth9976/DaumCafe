package com.google.android.gms.internal.measurement;

import java.util.ListIterator;

public final class d5 implements ListIterator {
    public final ListIterator b;

    public d5(a5 a50, int v) {
        super();
        this.b = a50.b.listIterator(v);
    }

    @Override
    public final void add(Object object0) {
        String s = (String)object0;
        throw new UnsupportedOperationException();
    }

    @Override
    public final boolean hasNext() {
        return this.b.hasNext();
    }

    @Override
    public final boolean hasPrevious() {
        return this.b.hasPrevious();
    }

    @Override
    public final Object next() {
        return (String)this.b.next();
    }

    @Override
    public final int nextIndex() {
        return this.b.nextIndex();
    }

    @Override
    public final Object previous() {
        return (String)this.b.previous();
    }

    @Override
    public final int previousIndex() {
        return this.b.previousIndex();
    }

    @Override
    public final void remove() {
        throw new UnsupportedOperationException();
    }

    @Override
    public final void set(Object object0) {
        String s = (String)object0;
        throw new UnsupportedOperationException();
    }
}


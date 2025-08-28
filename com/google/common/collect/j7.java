package com.google.common.collect;

import java.util.ListIterator;

public abstract class j7 extends i7 implements ListIterator {
    @Override
    public void add(Object object0) {
        throw new UnsupportedOperationException();
    }

    @Override
    public final boolean hasPrevious() {
        return ((ListIterator)this.b).hasPrevious();
    }

    @Override
    public final int nextIndex() {
        return ((ListIterator)this.b).nextIndex();
    }

    @Override
    public final Object previous() {
        return this.a(((ListIterator)this.b).previous());
    }

    @Override
    public final int previousIndex() {
        return ((ListIterator)this.b).previousIndex();
    }

    @Override
    public void set(Object object0) {
        throw new UnsupportedOperationException();
    }
}


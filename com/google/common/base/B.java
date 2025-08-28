package com.google.common.base;

import java.util.Iterator;
import java.util.NoSuchElementException;

public abstract class b implements Iterator {
    public AbstractIterator.State b;
    public Object c;

    public b() {
        super();
        this.b = AbstractIterator.State.NOT_READY;
    }

    public abstract Object a();

    @Override
    public final boolean hasNext() {
        AbstractIterator.State abstractIterator$State0 = AbstractIterator.State.FAILED;
        j0.checkState(this.b != abstractIterator$State0);
        switch(a.a[this.b.ordinal()]) {
            case 1: {
                return false;
            }
            case 2: {
                return true;
            }
            default: {
                this.b = abstractIterator$State0;
                this.c = this.a();
                if(this.b != AbstractIterator.State.DONE) {
                    this.b = AbstractIterator.State.READY;
                    return true;
                }
                return false;
            }
        }
    }

    @Override
    public final Object next() {
        if(!this.hasNext()) {
            throw new NoSuchElementException();
        }
        this.b = AbstractIterator.State.NOT_READY;
        Object object0 = this.c;
        this.c = null;
        return object0;
    }

    @Override
    public final void remove() {
        throw new UnsupportedOperationException();
    }
}


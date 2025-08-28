package com.google.common.collect;

import com.google.common.base.j0;
import java.util.NoSuchElementException;

public abstract class h extends x7 {
    public AbstractIterator.State b;
    public Object c;

    public h() {
        super();
        this.b = AbstractIterator.State.NOT_READY;
    }

    public final void a() {
        this.b = AbstractIterator.State.DONE;
    }

    public abstract Object computeNext();

    @Override
    public final boolean hasNext() {
        AbstractIterator.State abstractIterator$State0 = AbstractIterator.State.FAILED;
        j0.checkState(this.b != abstractIterator$State0);
        switch(g.a[this.b.ordinal()]) {
            case 1: {
                return false;
            }
            case 2: {
                return true;
            }
            default: {
                this.b = abstractIterator$State0;
                this.c = this.computeNext();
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

    public final Object peek() {
        if(!this.hasNext()) {
            throw new NoSuchElementException();
        }
        return this.c;
    }
}


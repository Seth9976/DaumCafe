package kotlin.collections;

import V7.a;
import java.util.Iterator;
import java.util.NoSuchElementException;

public abstract class b implements a, Iterator {
    public int b;
    public Object c;

    public b() {
        super();
    }

    public abstract void a();

    @Override
    public boolean hasNext() {
        switch(this.b) {
            case 0: {
                this.b = 3;
                this.a();
                return this.b == 1;
            }
            case 1: {
                return true;
            }
            case 2: {
                return false;
            }
            default: {
                throw new IllegalArgumentException("hasNext called when the iterator is in the FAILED state.");
            }
        }
    }

    @Override
    public Object next() {
        int v = this.b;
        if(v == 1) {
            this.b = 0;
            return this.c;
        }
        if(v != 2) {
            this.b = 3;
            this.a();
            if(this.b == 1) {
                this.b = 0;
                return this.c;
            }
        }
        throw new NoSuchElementException();
    }

    @Override
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}


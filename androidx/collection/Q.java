package androidx.collection;

import A.d;
import V7.c;
import java.util.Iterator;
import java.util.NoSuchElementException;

public abstract class q implements c, Iterator {
    public int b;
    public int c;
    public boolean d;

    public q(int v) {
        super();
        this.b = v;
    }

    public abstract Object a(int arg1);

    public abstract void b(int arg1);

    @Override
    public boolean hasNext() {
        return this.c < this.b;
    }

    @Override
    public Object next() {
        if(!this.hasNext()) {
            throw new NoSuchElementException();
        }
        Object object0 = this.a(this.c);
        ++this.c;
        this.d = true;
        return object0;
    }

    @Override
    public void remove() {
        if(!this.d) {
            d.throwIllegalStateException("Call next() before removing an element.");
        }
        int v = this.c - 1;
        this.c = v;
        this.b(v);
        --this.b;
        this.d = false;
    }
}


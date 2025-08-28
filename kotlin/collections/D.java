package kotlin.collections;

import V7.a;
import java.util.Iterator;
import java.util.NoSuchElementException;

public class d implements a, Iterator {
    public int b;
    public final g c;

    public d(g g0) {
        this.c = g0;
        super();
    }

    @Override
    public boolean hasNext() {
        return this.b < this.c.size();
    }

    @Override
    public Object next() {
        if(!this.hasNext()) {
            throw new NoSuchElementException();
        }
        int v = this.b;
        this.b = v + 1;
        return this.c.get(v);
    }

    @Override
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}


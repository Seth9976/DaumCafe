package kotlin.collections;

import V7.a;
import java.util.Enumeration;
import java.util.Iterator;

public final class j0 implements a, Iterator {
    public final Enumeration b;

    public j0(Enumeration enumeration0) {
        super();
        this.b = enumeration0;
    }

    @Override
    public boolean hasNext() {
        return this.b.hasMoreElements();
    }

    @Override
    public Object next() {
        return this.b.nextElement();
    }

    @Override
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}


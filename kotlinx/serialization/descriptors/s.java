package kotlinx.serialization.descriptors;

import V7.a;
import java.util.Iterator;

public final class s implements a, Iterator {
    public int b;
    public final r c;

    public s(r r0) {
        super();
        this.c = r0;
        this.b = r0.getElementsCount();
    }

    @Override
    public boolean hasNext() {
        return this.b > 0;
    }

    @Override
    public Object next() {
        return this.next();
    }

    public r next() {
        int v = this.c.getElementsCount();
        int v1 = this.b;
        this.b = v1 - 1;
        return this.c.getElementDescriptor(v - v1);
    }

    @Override
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}


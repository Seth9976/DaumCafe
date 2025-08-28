package kotlin.collections;

import V7.a;
import java.util.Iterator;

public abstract class v0 implements a, Iterator {
    public v0() {
        super();
    }

    public final Float next() {
        return this.nextFloat();
    }

    @Override
    public Object next() {
        return this.nextFloat();
    }

    public abstract float nextFloat();

    @Override
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}


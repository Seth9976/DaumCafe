package kotlin.collections;

import V7.a;
import java.util.Iterator;

public abstract class t0 implements a, Iterator {
    public t0() {
        super();
    }

    public final Double next() {
        return this.nextDouble();
    }

    @Override
    public Object next() {
        return this.nextDouble();
    }

    public abstract double nextDouble();

    @Override
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}


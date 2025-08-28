package kotlin.collections;

import V7.a;
import java.util.Iterator;

public abstract class c0 implements a, Iterator {
    public c0() {
        super();
    }

    public final Boolean next() {
        return Boolean.valueOf(this.nextBoolean());
    }

    @Override
    public Object next() {
        return Boolean.valueOf(this.nextBoolean());
    }

    public abstract boolean nextBoolean();

    @Override
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}


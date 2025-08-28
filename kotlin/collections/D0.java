package kotlin.collections;

import V7.a;
import java.util.Iterator;

public abstract class d0 implements a, Iterator {
    public d0() {
        super();
    }

    public final Byte next() {
        return this.nextByte();
    }

    @Override
    public Object next() {
        return this.nextByte();
    }

    public abstract byte nextByte();

    @Override
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}


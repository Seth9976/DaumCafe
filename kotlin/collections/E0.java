package kotlin.collections;

import V7.a;
import java.util.Iterator;

public abstract class e0 implements a, Iterator {
    public e0() {
        super();
    }

    public final Character next() {
        return Character.valueOf(this.nextChar());
    }

    @Override
    public Object next() {
        return Character.valueOf(this.nextChar());
    }

    public abstract char nextChar();

    @Override
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}


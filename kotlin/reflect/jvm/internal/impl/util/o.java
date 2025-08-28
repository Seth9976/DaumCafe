package kotlin.reflect.jvm.internal.impl.util;

import V7.a;
import java.util.Iterator;
import java.util.NoSuchElementException;

public final class o implements a, Iterator {
    @Override
    public boolean hasNext() {
        return false;
    }

    @Override
    public Object next() {
        return this.next();
    }

    public Void next() {
        throw new NoSuchElementException();
    }

    @Override
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}


package kotlin.reflect.jvm.internal.impl.util;

import V7.a;
import java.util.Iterator;
import java.util.NoSuchElementException;

public final class y implements a, Iterator {
    public boolean b;
    public final z c;

    public y(z z0) {
        super();
        this.c = z0;
        this.b = true;
    }

    @Override
    public boolean hasNext() {
        return this.b;
    }

    @Override
    public Object next() {
        if(!this.b) {
            throw new NoSuchElementException();
        }
        this.b = false;
        return this.c.getValue();
    }

    @Override
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}


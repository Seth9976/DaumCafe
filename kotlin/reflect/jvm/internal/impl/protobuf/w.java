package kotlin.reflect.jvm.internal.impl.protobuf;

import java.util.Iterator;

public final class W implements Iterator {
    public final Iterator b;

    public W(X x0) {
        super();
        this.b = x0.b.iterator();
    }

    @Override
    public boolean hasNext() {
        return this.b.hasNext();
    }

    @Override
    public Object next() {
        return this.next();
    }

    public String next() {
        return this.b.next();
    }

    @Override
    public void remove() {
        throw new UnsupportedOperationException();
    }
}


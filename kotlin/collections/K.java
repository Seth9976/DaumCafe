package kotlin.collections;

import V7.a;
import java.util.Iterator;
import java.util.Map.Entry;

public final class k implements a, Iterator {
    public final Iterator b;

    public k(Iterator iterator0) {
        super();
        this.b = iterator0;
    }

    @Override
    public boolean hasNext() {
        return this.b.hasNext();
    }

    @Override
    public Object next() {
        Object object0 = this.b.next();
        return ((Map.Entry)object0).getValue();
    }

    @Override
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}


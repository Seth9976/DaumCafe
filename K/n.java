package K;

import I.b;
import V7.a;
import java.util.Iterator;
import java.util.Map.Entry;

public final class n implements a, Iterator {
    public static final int $stable = 8;
    public final q b;

    public n(d d0) {
        super();
        this.b = new q(d0.getFirstKey$runtime_release(), d0.getHashMap$runtime_release());
    }

    @Override
    public boolean hasNext() {
        return this.b.hasNext();
    }

    @Override
    public Object next() {
        return this.next();
    }

    public Map.Entry next() {
        return new b(this.b.getNextKey$runtime_release(), this.b.next().getValue());
    }

    @Override
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}


package K;

import V7.a;
import java.util.Iterator;

public final class p implements a, Iterator {
    public static final int $stable = 8;
    public final q b;

    public p(d d0) {
        super();
        this.b = new q(d0.getFirstKey$runtime_release(), d0.getHashMap$runtime_release());
    }

    @Override
    public boolean hasNext() {
        return this.b.hasNext();
    }

    @Override
    public Object next() {
        this.b.next();
        return this.b.getNextKey$runtime_release();
    }

    @Override
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}


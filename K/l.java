package K;

import V7.c;
import java.util.Iterator;

public final class l implements c, Iterator {
    public static final int $stable = 8;
    public final j b;

    public l(e e0) {
        super();
        this.b = new j(e0.getFirstKey$runtime_release(), e0);
    }

    @Override
    public boolean hasNext() {
        return this.b.hasNext();
    }

    @Override
    public Object next() {
        return this.b.next().getValue();
    }

    @Override
    public void remove() {
        this.b.remove();
    }
}


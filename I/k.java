package I;

import java.util.Iterator;
import kotlin.collections.q;

public final class k extends q {
    public static final int $stable = 8;
    public final g b;

    public k(g g0) {
        super();
        this.b = g0;
    }

    @Override  // kotlin.collections.q
    public boolean add(Object object0) {
        throw new UnsupportedOperationException();
    }

    @Override
    public void clear() {
        this.b.clear();
    }

    @Override
    public boolean contains(Object object0) {
        return this.b.containsKey(object0);
    }

    @Override  // kotlin.collections.q
    public int getSize() {
        return this.b.size();
    }

    @Override
    public Iterator iterator() {
        return new l(this.b);
    }

    @Override
    public boolean remove(Object object0) {
        g g0 = this.b;
        if(g0.containsKey(object0)) {
            g0.remove(object0);
            return true;
        }
        return false;
    }
}


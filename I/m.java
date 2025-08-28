package I;

import java.util.Iterator;
import kotlin.collections.n;

public final class m extends n {
    public static final int $stable = 8;
    public final g b;

    public m(g g0) {
        super();
        this.b = g0;
    }

    @Override  // kotlin.collections.n
    public boolean add(Object object0) {
        throw new UnsupportedOperationException();
    }

    @Override
    public void clear() {
        this.b.clear();
    }

    @Override
    public boolean contains(Object object0) {
        return this.b.containsValue(object0);
    }

    @Override  // kotlin.collections.n
    public int getSize() {
        return this.b.size();
    }

    @Override
    public Iterator iterator() {
        return new I.n(this.b);
    }
}


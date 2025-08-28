package K;

import java.util.Iterator;
import kotlin.collections.n;

public final class k extends n {
    public static final int $stable = 8;
    public final e b;

    public k(e e0) {
        super();
        this.b = e0;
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
        return new l(this.b);
    }
}


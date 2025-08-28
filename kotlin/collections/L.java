package kotlin.collections;

import java.util.Iterator;

public final class l extends a {
    public final m b;

    public l(m m0) {
        super();
        this.b = m0;
    }

    @Override  // kotlin.collections.a
    public boolean contains(Object object0) {
        return this.b.containsValue(object0);
    }

    @Override  // kotlin.collections.a
    public int getSize() {
        return this.b.size();
    }

    @Override  // kotlin.collections.a
    public Iterator iterator() {
        return new k(this.b.entrySet().iterator());
    }
}


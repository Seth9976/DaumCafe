package kotlin.collections;

import java.util.Iterator;

public final class j extends s {
    public final m b;

    public j(m m0) {
        super();
        this.b = m0;
    }

    @Override  // kotlin.collections.a
    public boolean contains(Object object0) {
        return this.b.containsKey(object0);
    }

    @Override  // kotlin.collections.a
    public int getSize() {
        return this.b.size();
    }

    @Override  // kotlin.collections.s
    public Iterator iterator() {
        return new i(this.b.entrySet().iterator());
    }
}


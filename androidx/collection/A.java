package androidx.collection;

import java.util.AbstractSet;
import java.util.Iterator;

public final class a extends AbstractSet {
    public final f b;

    public a(f f0) {
        this.b = f0;
        super();
    }

    @Override
    public Iterator iterator() {
        return new d(this.b);
    }

    @Override
    public int size() {
        return this.b.size();
    }
}


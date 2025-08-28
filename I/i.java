package I;

import java.util.Iterator;
import java.util.Map.Entry;
import kotlin.jvm.internal.A;

public final class i extends a {
    public static final int $stable = 8;
    public final g b;

    public i(g g0) {
        super();
        this.b = g0;
    }

    @Override  // kotlin.collections.q
    public boolean add(Object object0) {
        return this.add(((Map.Entry)object0));
    }

    public boolean add(Map.Entry map$Entry0) {
        throw new UnsupportedOperationException();
    }

    @Override
    public void clear() {
        this.b.clear();
    }

    @Override  // I.a
    public boolean containsEntry(Map.Entry map$Entry0) {
        Object object0 = map$Entry0.getKey();
        Object object1 = this.b.get(object0);
        return object1 == null ? map$Entry0.getValue() == null && this.b.containsKey(map$Entry0.getKey()) : A.areEqual(object1, map$Entry0.getValue());
    }

    @Override  // kotlin.collections.q
    public int getSize() {
        return this.b.size();
    }

    @Override
    public Iterator iterator() {
        return new j(this.b);
    }

    @Override  // I.a
    public boolean removeEntry(Map.Entry map$Entry0) {
        Object object0 = map$Entry0.getKey();
        Object object1 = map$Entry0.getValue();
        return this.b.remove(object0, object1);
    }
}


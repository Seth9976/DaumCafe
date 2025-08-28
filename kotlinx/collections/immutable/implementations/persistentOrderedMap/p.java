package kotlinx.collections.immutable.implementations.persistentOrderedMap;

import D8.b;
import java.util.Iterator;
import kotlin.collections.a;
import kotlin.jvm.internal.A;

public final class p extends a implements b {
    public final PersistentOrderedMap b;

    public p(PersistentOrderedMap persistentOrderedMap0) {
        A.checkNotNullParameter(persistentOrderedMap0, "map");
        super();
        this.b = persistentOrderedMap0;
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
        return new q(this.b);
    }
}


package kotlinx.collections.immutable.implementations.persistentOrderedMap;

import D8.g;
import F8.e;
import java.util.Iterator;
import java.util.Map.Entry;
import kotlin.collections.s;
import kotlin.jvm.internal.A;

public final class k extends s implements g {
    public final PersistentOrderedMap b;

    public k(PersistentOrderedMap persistentOrderedMap0) {
        A.checkNotNullParameter(persistentOrderedMap0, "map");
        super();
        this.b = persistentOrderedMap0;
    }

    @Override  // kotlin.collections.a
    public final boolean contains(Object object0) {
        return object0 instanceof Map.Entry ? this.contains(((Map.Entry)object0)) : false;
    }

    public boolean contains(Map.Entry map$Entry0) {
        A.checkNotNullParameter(map$Entry0, "element");
        return e.INSTANCE.containsEntry$kotlinx_collections_immutable(this.b, map$Entry0);
    }

    @Override  // kotlin.collections.a
    public int getSize() {
        return this.b.size();
    }

    @Override  // kotlin.collections.s
    public Iterator iterator() {
        return new l(this.b);
    }
}


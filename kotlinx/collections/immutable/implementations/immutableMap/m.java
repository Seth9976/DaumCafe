package kotlinx.collections.immutable.implementations.immutableMap;

import D8.g;
import F8.e;
import java.util.Iterator;
import java.util.Map.Entry;
import kotlin.collections.s;
import kotlin.jvm.internal.A;

public final class m extends s implements g {
    public final PersistentHashMap b;

    public m(PersistentHashMap persistentHashMap0) {
        A.checkNotNullParameter(persistentHashMap0, "map");
        super();
        this.b = persistentHashMap0;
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
        return new n(this.b.getNode$kotlinx_collections_immutable());
    }
}


package kotlinx.collections.immutable.implementations.immutableMap;

import D8.b;
import java.util.Iterator;
import kotlin.collections.a;
import kotlin.jvm.internal.A;

public final class q extends a implements b {
    public final PersistentHashMap b;

    public q(PersistentHashMap persistentHashMap0) {
        A.checkNotNullParameter(persistentHashMap0, "map");
        super();
        this.b = persistentHashMap0;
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
        return new r(this.b.getNode$kotlinx_collections_immutable());
    }
}


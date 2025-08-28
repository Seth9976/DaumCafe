package kotlinx.collections.immutable.implementations.immutableMap;

import D8.g;
import java.util.Iterator;
import kotlin.collections.s;
import kotlin.jvm.internal.A;

public final class o extends s implements g {
    public final PersistentHashMap b;

    public o(PersistentHashMap persistentHashMap0) {
        A.checkNotNullParameter(persistentHashMap0, "map");
        super();
        this.b = persistentHashMap0;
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
        return new p(this.b.getNode$kotlinx_collections_immutable());
    }
}


package kotlinx.collections.immutable.implementations.persistentOrderedMap;

import V7.a;
import java.util.Iterator;
import java.util.Map.Entry;
import kotlin.jvm.internal.A;
import kotlinx.collections.immutable.implementations.immutableMap.b;

public final class l implements a, Iterator {
    public final o b;

    public l(PersistentOrderedMap persistentOrderedMap0) {
        A.checkNotNullParameter(persistentOrderedMap0, "map");
        super();
        this.b = new o(persistentOrderedMap0.getFirstKey$kotlinx_collections_immutable(), persistentOrderedMap0.getHashMap$kotlinx_collections_immutable());
    }

    @Override
    public boolean hasNext() {
        return this.b.hasNext();
    }

    @Override
    public Object next() {
        return this.next();
    }

    public Map.Entry next() {
        return new b(this.b.getNextKey$kotlinx_collections_immutable(), this.b.next().getValue());
    }

    @Override
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}


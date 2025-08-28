package kotlinx.collections.immutable.implementations.persistentOrderedMap;

import V7.a;
import java.util.Iterator;
import kotlin.jvm.internal.A;

public final class n implements a, Iterator {
    public final o b;

    public n(PersistentOrderedMap persistentOrderedMap0) {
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
        this.b.next();
        return this.b.getNextKey$kotlinx_collections_immutable();
    }

    @Override
    public void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}


package kotlinx.collections.immutable.implementations.persistentOrderedMap;

import V7.c;
import java.util.Iterator;
import kotlin.jvm.internal.A;

public final class g implements c, Iterator {
    public final h b;

    public g(PersistentOrderedMapBuilder persistentOrderedMapBuilder0) {
        A.checkNotNullParameter(persistentOrderedMapBuilder0, "map");
        super();
        this.b = new h(persistentOrderedMapBuilder0.getFirstKey$kotlinx_collections_immutable(), persistentOrderedMapBuilder0);
    }

    @Override
    public boolean hasNext() {
        return this.b.hasNext();
    }

    @Override
    public Object next() {
        this.b.next();
        return this.b.getLastIteratedKey$kotlinx_collections_immutable();
    }

    @Override
    public void remove() {
        this.b.remove();
    }
}


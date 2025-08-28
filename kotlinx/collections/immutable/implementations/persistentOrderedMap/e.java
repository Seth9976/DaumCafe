package kotlinx.collections.immutable.implementations.persistentOrderedMap;

import V7.c;
import java.util.Iterator;
import java.util.Map.Entry;
import kotlin.jvm.internal.A;

public final class e implements c, Iterator {
    public final h b;

    public e(PersistentOrderedMapBuilder persistentOrderedMapBuilder0) {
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
        return this.next();
    }

    public Map.Entry next() {
        a a0 = this.b.next();
        return new b(this.b.getBuilder$kotlinx_collections_immutable().getHashMapBuilder$kotlinx_collections_immutable(), this.b.getLastIteratedKey$kotlinx_collections_immutable(), a0);
    }

    @Override
    public void remove() {
        this.b.remove();
    }
}


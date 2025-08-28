package kotlinx.collections.immutable.implementations.persistentOrderedMap;

import F8.e;
import java.util.Iterator;
import java.util.Map.Entry;
import kotlin.jvm.internal.A;
import kotlinx.collections.immutable.implementations.immutableMap.a;

public final class d extends a {
    public final PersistentOrderedMapBuilder b;

    public d(PersistentOrderedMapBuilder persistentOrderedMapBuilder0) {
        A.checkNotNullParameter(persistentOrderedMapBuilder0, "builder");
        super();
        this.b = persistentOrderedMapBuilder0;
    }

    @Override  // kotlin.collections.q
    public boolean add(Object object0) {
        return this.add(((Map.Entry)object0));
    }

    public boolean add(Map.Entry map$Entry0) {
        A.checkNotNullParameter(map$Entry0, "element");
        throw new UnsupportedOperationException();
    }

    @Override
    public void clear() {
        this.b.clear();
    }

    @Override  // kotlinx.collections.immutable.implementations.immutableMap.a
    public boolean containsEntry(Map.Entry map$Entry0) {
        A.checkNotNullParameter(map$Entry0, "element");
        return e.INSTANCE.containsEntry$kotlinx_collections_immutable(this.b, map$Entry0);
    }

    @Override  // kotlin.collections.q
    public int getSize() {
        return this.b.size();
    }

    @Override
    public Iterator iterator() {
        return new kotlinx.collections.immutable.implementations.persistentOrderedMap.e(this.b);
    }

    @Override  // kotlinx.collections.immutable.implementations.immutableMap.a
    public boolean removeEntry(Map.Entry map$Entry0) {
        A.checkNotNullParameter(map$Entry0, "element");
        Object object0 = map$Entry0.getKey();
        Object object1 = map$Entry0.getValue();
        return this.b.remove(object0, object1);
    }
}


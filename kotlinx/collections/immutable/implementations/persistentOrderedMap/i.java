package kotlinx.collections.immutable.implementations.persistentOrderedMap;

import java.util.Iterator;
import kotlin.collections.n;
import kotlin.jvm.internal.A;

public final class i extends n {
    public final PersistentOrderedMapBuilder b;

    public i(PersistentOrderedMapBuilder persistentOrderedMapBuilder0) {
        A.checkNotNullParameter(persistentOrderedMapBuilder0, "builder");
        super();
        this.b = persistentOrderedMapBuilder0;
    }

    @Override  // kotlin.collections.n
    public boolean add(Object object0) {
        throw new UnsupportedOperationException();
    }

    @Override
    public void clear() {
        this.b.clear();
    }

    @Override
    public boolean contains(Object object0) {
        return this.b.containsValue(object0);
    }

    @Override  // kotlin.collections.n
    public int getSize() {
        return this.b.size();
    }

    @Override
    public Iterator iterator() {
        return new j(this.b);
    }
}


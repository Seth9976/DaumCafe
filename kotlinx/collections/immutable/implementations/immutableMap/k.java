package kotlinx.collections.immutable.implementations.immutableMap;

import java.util.Iterator;
import kotlin.collections.n;
import kotlin.jvm.internal.A;

public final class k extends n {
    public final PersistentHashMapBuilder b;

    public k(PersistentHashMapBuilder persistentHashMapBuilder0) {
        A.checkNotNullParameter(persistentHashMapBuilder0, "builder");
        super();
        this.b = persistentHashMapBuilder0;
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
        return new l(this.b);
    }
}


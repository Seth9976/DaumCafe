package kotlinx.collections.immutable.implementations.persistentOrderedMap;

import java.util.Iterator;
import kotlin.collections.q;
import kotlin.jvm.internal.A;

public final class f extends q {
    public final PersistentOrderedMapBuilder b;

    public f(PersistentOrderedMapBuilder persistentOrderedMapBuilder0) {
        A.checkNotNullParameter(persistentOrderedMapBuilder0, "builder");
        super();
        this.b = persistentOrderedMapBuilder0;
    }

    @Override  // kotlin.collections.q
    public boolean add(Object object0) {
        throw new UnsupportedOperationException();
    }

    @Override
    public void clear() {
        this.b.clear();
    }

    @Override
    public boolean contains(Object object0) {
        return this.b.containsKey(object0);
    }

    @Override  // kotlin.collections.q
    public int getSize() {
        return this.b.size();
    }

    @Override
    public Iterator iterator() {
        return new g(this.b);
    }

    @Override
    public boolean remove(Object object0) {
        PersistentOrderedMapBuilder persistentOrderedMapBuilder0 = this.b;
        if(persistentOrderedMapBuilder0.containsKey(object0)) {
            persistentOrderedMapBuilder0.remove(object0);
            return true;
        }
        return false;
    }
}


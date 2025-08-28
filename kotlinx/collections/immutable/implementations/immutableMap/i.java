package kotlinx.collections.immutable.implementations.immutableMap;

import java.util.Iterator;
import kotlin.collections.q;
import kotlin.jvm.internal.A;

public final class i extends q {
    public final PersistentHashMapBuilder b;

    public i(PersistentHashMapBuilder persistentHashMapBuilder0) {
        A.checkNotNullParameter(persistentHashMapBuilder0, "builder");
        super();
        this.b = persistentHashMapBuilder0;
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
        return new j(this.b);
    }

    @Override
    public boolean remove(Object object0) {
        PersistentHashMapBuilder persistentHashMapBuilder0 = this.b;
        if(persistentHashMapBuilder0.containsKey(object0)) {
            persistentHashMapBuilder0.remove(object0);
            return true;
        }
        return false;
    }
}


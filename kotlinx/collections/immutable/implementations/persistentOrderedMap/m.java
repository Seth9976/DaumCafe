package kotlinx.collections.immutable.implementations.persistentOrderedMap;

import D8.g;
import java.util.Iterator;
import kotlin.collections.s;
import kotlin.jvm.internal.A;

public final class m extends s implements g {
    public final PersistentOrderedMap b;

    public m(PersistentOrderedMap persistentOrderedMap0) {
        A.checkNotNullParameter(persistentOrderedMap0, "map");
        super();
        this.b = persistentOrderedMap0;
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
        return new n(this.b);
    }
}


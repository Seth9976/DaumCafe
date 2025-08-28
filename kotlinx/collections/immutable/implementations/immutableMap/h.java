package kotlinx.collections.immutable.implementations.immutableMap;

import V7.c;
import java.util.Iterator;
import java.util.Map.Entry;
import kotlin.jvm.internal.A;

public final class h implements c, Iterator {
    public final f b;

    public h(PersistentHashMapBuilder persistentHashMapBuilder0) {
        A.checkNotNullParameter(persistentHashMapBuilder0, "builder");
        super();
        v[] arr_v = new v[8];
        for(int v = 0; v < 8; ++v) {
            arr_v[v] = new z(this);
        }
        this.b = new f(persistentHashMapBuilder0, arr_v);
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
        return (Map.Entry)this.b.next();
    }

    @Override
    public void remove() {
        this.b.remove();
    }

    public final void setValue(Object object0, Object object1) {
        this.b.setValue(object0, object1);
    }
}


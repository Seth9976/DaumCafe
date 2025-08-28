package kotlinx.collections.immutable.implementations.immutableMap;

import V7.c;
import java.util.ConcurrentModificationException;
import java.util.NoSuchElementException;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.M;

public class f extends e implements c {
    public final PersistentHashMapBuilder e;
    public Object f;
    public boolean g;
    public int h;

    public f(PersistentHashMapBuilder persistentHashMapBuilder0, v[] arr_v) {
        A.checkNotNullParameter(persistentHashMapBuilder0, "builder");
        A.checkNotNullParameter(arr_v, "path");
        super(persistentHashMapBuilder0.getNode$kotlinx_collections_immutable(), arr_v);
        this.e = persistentHashMapBuilder0;
        this.h = persistentHashMapBuilder0.getModCount$kotlinx_collections_immutable();
    }

    public final void c(int v, u u0, Object object0, int v1) {
        v[] arr_v = this.b;
        if(v1 * 5 > 30) {
            arr_v[v1].reset(u0.getBuffer$kotlinx_collections_immutable(), u0.getBuffer$kotlinx_collections_immutable().length, 0);
            while(!A.areEqual(arr_v[v1].currentKey(), object0)) {
                arr_v[v1].moveToNextKey();
            }
            this.c = v1;
            return;
        }
        int v2 = v >> v1 * 5 & 0x1F;
        if(u0.hasEntryAt$kotlinx_collections_immutable(1 << v2)) {
            arr_v[v1].reset(u0.getBuffer$kotlinx_collections_immutable(), u0.entryCount$kotlinx_collections_immutable() * 2, u0.entryKeyIndex$kotlinx_collections_immutable(1 << v2));
            this.c = v1;
            return;
        }
        int v3 = u0.nodeIndex$kotlinx_collections_immutable(1 << v2);
        u u1 = u0.nodeAtIndex$kotlinx_collections_immutable(v3);
        arr_v[v1].reset(u0.getBuffer$kotlinx_collections_immutable(), u0.entryCount$kotlinx_collections_immutable() * 2, v3);
        this.c(v, u1, object0, v1 + 1);
    }

    @Override  // kotlinx.collections.immutable.implementations.immutableMap.e
    public Object next() {
        if(this.e.getModCount$kotlinx_collections_immutable() != this.h) {
            throw new ConcurrentModificationException();
        }
        if(!this.hasNext()) {
            throw new NoSuchElementException();
        }
        this.f = this.b[this.c].currentKey();
        this.g = true;
        return super.next();
    }

    @Override  // kotlinx.collections.immutable.implementations.immutableMap.e
    public void remove() {
        if(!this.g) {
            throw new IllegalStateException();
        }
        PersistentHashMapBuilder persistentHashMapBuilder0 = this.e;
        if(this.hasNext()) {
            Object object0 = this.b[this.c].currentKey();
            Object object1 = this.f;
            M.asMutableMap(persistentHashMapBuilder0).remove(object1);
            this.c((object0 == null ? 0 : object0.hashCode()), persistentHashMapBuilder0.getNode$kotlinx_collections_immutable(), object0, 0);
        }
        else {
            Object object2 = this.f;
            M.asMutableMap(persistentHashMapBuilder0).remove(object2);
        }
        this.f = null;
        this.g = false;
        this.h = persistentHashMapBuilder0.getModCount$kotlinx_collections_immutable();
    }

    public final void setValue(Object object0, Object object1) {
        PersistentHashMapBuilder persistentHashMapBuilder0 = this.e;
        if(!persistentHashMapBuilder0.containsKey(object0)) {
            return;
        }
        if(this.hasNext()) {
            Object object2 = this.b[this.c].currentKey();
            persistentHashMapBuilder0.put(object0, object1);
            this.c((object2 == null ? 0 : object2.hashCode()), persistentHashMapBuilder0.getNode$kotlinx_collections_immutable(), object2, 0);
        }
        else {
            persistentHashMapBuilder0.put(object0, object1);
        }
        this.h = persistentHashMapBuilder0.getModCount$kotlinx_collections_immutable();
    }
}


package kotlinx.collections.immutable.implementations.immutableMap;

import kotlin.jvm.internal.A;

public final class j extends f {
    public j(PersistentHashMapBuilder persistentHashMapBuilder0) {
        A.checkNotNullParameter(persistentHashMapBuilder0, "builder");
        v[] arr_v = new v[8];
        for(int v = 0; v < 8; ++v) {
            arr_v[v] = new x();
        }
        super(persistentHashMapBuilder0, arr_v);
    }
}


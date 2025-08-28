package kotlinx.collections.immutable.implementations.immutableMap;

import kotlin.jvm.internal.A;

public final class l extends f {
    public l(PersistentHashMapBuilder persistentHashMapBuilder0) {
        A.checkNotNullParameter(persistentHashMapBuilder0, "builder");
        v[] arr_v = new v[8];
        for(int v = 0; v < 8; ++v) {
            arr_v[v] = new kotlinx.collections.immutable.implementations.immutableMap.A();
        }
        super(persistentHashMapBuilder0, arr_v);
    }
}


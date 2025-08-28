package kotlinx.collections.immutable.implementations.immutableMap;

import kotlin.jvm.internal.A;

public final class n extends e {
    public n(u u0) {
        A.checkNotNullParameter(u0, "node");
        v[] arr_v = new v[8];
        for(int v = 0; v < 8; ++v) {
            arr_v[v] = new w();
        }
        super(u0, arr_v);
    }
}


package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class x {
    public x(s s0) {
        super();
    }

    public final K0 create(K0 k00, K0 k01) {
        A.checkNotNullParameter(k00, "first");
        A.checkNotNullParameter(k01, "second");
        if(k00.isEmpty()) {
            return k01;
        }
        return k01.isEmpty() ? k00 : new y(k00, k01, null);
    }
}


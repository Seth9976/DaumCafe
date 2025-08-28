package kotlin.reflect.jvm.internal.impl.utils;

import java.util.Collection;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class r {
    public r(s s0) {
        super();
    }

    public final t create() {
        return new t(null);
    }

    public final t create(Collection collection0) {
        A.checkNotNullParameter(collection0, "set");
        t t0 = new t(null);
        t0.addAll(collection0);
        return t0;
    }
}


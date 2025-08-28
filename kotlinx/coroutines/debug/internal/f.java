package kotlinx.coroutines.debug.internal;

import kotlin.jvm.internal.A;
import kotlinx.coroutines.internal.N;

public abstract class f {
    public static final N a;
    public static final o b;
    public static final o c;

    static {
        f.a = new N("REHASH");
        f.b = new o(null);
        f.c = new o(Boolean.TRUE);
    }

    public static final N access$getREHASH$p() {
        return f.a;
    }

    public static final o access$mark(Object object0) {
        if(object0 == null) {
            return f.b;
        }
        return A.areEqual(object0, Boolean.TRUE) ? f.c : new o(object0);
    }

    public static final Void access$noImpl() {
        throw new UnsupportedOperationException("not implemented");
    }
}


package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.s;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.r;
import kotlin.reflect.jvm.internal.impl.descriptors.u0;

public final class c0 {
    public c0(s s0) {
        super();
    }

    public static final void access$assertRecursionDepth(c0 c00, int v, u0 u00) {
        c00.getClass();
        if(v > 100) {
            throw new AssertionError("Too deep recursion while expanding type alias " + ((r)u00).getName());
        }
    }
}


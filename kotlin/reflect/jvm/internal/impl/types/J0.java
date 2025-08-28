package kotlin.reflect.jvm.internal.impl.types;

import kotlin.reflect.jvm.internal.impl.descriptors.annotations.i;
import kotlin.reflect.jvm.internal.impl.descriptors.m;

public abstract class j0 {
    public static m0 toAttributes$default(k0 k00, i i0, x0 x00, m m0, int v, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: toAttributes");
        }
        if((v & 2) != 0) {
            x00 = null;
        }
        if((v & 4) != 0) {
            m0 = null;
        }
        return ((q)k00).toAttributes(i0, x00, m0);
    }
}


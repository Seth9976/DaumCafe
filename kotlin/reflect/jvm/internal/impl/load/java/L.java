package kotlin.reflect.jvm.internal.impl.load.java;

import i8.u;
import kotlin.reflect.jvm.internal.impl.name.d;

public abstract class l {
    public static u findPackage$default(n n0, d d0, boolean z, int v, Object object0) {
        if(object0 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: findPackage");
        }
        if((v & 2) != 0) {
            z = true;
        }
        return ((e8.d)n0).findPackage(d0, z);
    }
}


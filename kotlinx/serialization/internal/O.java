package kotlinx.serialization.internal;

import U7.l;
import U7.p;
import kotlin.jvm.internal.A;

public abstract class o {
    public static final boolean a;

    static {
        boolean z = false;
        try {
            Class.forName("java.lang.ClassValue");
            z = true;
        }
        catch(Throwable unused_ex) {
        }
        o.a = z;
    }

    public static final E0 createCache(l l0) {
        A.checkNotNullParameter(l0, "factory");
        return o.a ? new ClassValueCache(l0) : new u(l0);
    }

    public static final q0 createParametrizedCache(p p0) {
        A.checkNotNullParameter(p0, "factory");
        return o.a ? new ClassValueParametrizedCache(p0) : new v(p0);
    }
}


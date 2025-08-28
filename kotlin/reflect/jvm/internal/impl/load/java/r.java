package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.reflect.jvm.internal.impl.descriptors.m;
import kotlin.reflect.jvm.internal.impl.descriptors.q;
import t8.h;

public final class r extends kotlin.reflect.jvm.internal.impl.descriptors.r {
    public static void a(int v) {
        Object[] arr_object = new Object[3];
        arr_object[0] = v == 1 ? "from" : "what";
        arr_object[1] = "kotlin/reflect/jvm/internal/impl/load/java/JavaDescriptorVisibilities$1";
        arr_object[2] = "isVisible";
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter \'%s\' of %s.%s must not be null", arr_object));
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.G
    public boolean isVisible(h h0, q q0, m m0, boolean z) {
        if(q0 != null) {
            if(m0 != null) {
                return u.c(q0, m0);
            }
            r.a(1);
            throw null;
        }
        r.a(0);
        throw null;
    }
}


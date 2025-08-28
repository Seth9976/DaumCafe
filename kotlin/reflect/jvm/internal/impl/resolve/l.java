package kotlin.reflect.jvm.internal.impl.resolve;

import kotlin.reflect.jvm.internal.impl.types.checker.g;
import kotlin.reflect.jvm.internal.impl.types.x0;

public final class l implements g {
    public static void a(int v) {
        Object[] arr_object = new Object[3];
        arr_object[0] = v == 1 ? "b" : "a";
        arr_object[1] = "kotlin/reflect/jvm/internal/impl/resolve/OverridingUtil$1";
        arr_object[2] = "equals";
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter \'%s\' of %s.%s must not be null", arr_object));
    }

    @Override  // kotlin.reflect.jvm.internal.impl.types.checker.g
    public boolean equals(x0 x00, x0 x01) {
        if(x00 != null) {
            if(x01 != null) {
                return x00.equals(x01);
            }
            l.a(1);
            throw null;
        }
        l.a(0);
        throw null;
    }
}


package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.c;
import kotlin.reflect.jvm.internal.impl.descriptors.f;

public final class t implements u {
    public static void a(int v) {
        Object[] arr_object = new Object[3];
        arr_object[0] = v == 1 ? "unresolvedSuperClasses" : "descriptor";
        arr_object[1] = "kotlin/reflect/jvm/internal/impl/serialization/deserialization/ErrorReporter$1";
        arr_object[2] = v == 2 ? "reportCannotInferVisibility" : "reportIncompleteHierarchy";
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter \'%s\' of %s.%s must not be null", arr_object));
    }

    @Override  // kotlin.reflect.jvm.internal.impl.serialization.deserialization.u
    public void reportCannotInferVisibility(c c0) {
        if(c0 != null) {
            return;
        }
        t.a(2);
        throw null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.serialization.deserialization.u
    public void reportIncompleteHierarchy(f f0, List list0) {
        if(f0 != null) {
            if(list0 != null) {
                return;
            }
            t.a(1);
            throw null;
        }
        t.a(0);
        throw null;
    }
}


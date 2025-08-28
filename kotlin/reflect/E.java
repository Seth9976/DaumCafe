package kotlin.reflect;

import kotlin.jvm.internal.A;

public abstract class e {
    public static final Object cast(d d0, Object object0) {
        A.checkNotNullParameter(d0, "<this>");
        if(!d0.isInstance(object0)) {
            throw new ClassCastException("Value cannot be cast to " + d0.getQualifiedName());
        }
        A.checkNotNull(object0, "null cannot be cast to non-null type T of kotlin.reflect.KClasses.cast");
        return object0;
    }

    public static final Object safeCast(d d0, Object object0) {
        A.checkNotNullParameter(d0, "<this>");
        if(d0.isInstance(object0)) {
            A.checkNotNull(object0, "null cannot be cast to non-null type T of kotlin.reflect.KClasses.safeCast");
            return object0;
        }
        return null;
    }
}


package kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import V7.a;

public interface i extends a, Iterable {
    public static final g Companion;

    static {
        i.Companion = g.a;
    }

    d findAnnotation(kotlin.reflect.jvm.internal.impl.name.d arg1);

    boolean hasAnnotation(kotlin.reflect.jvm.internal.impl.name.d arg1);

    boolean isEmpty();
}


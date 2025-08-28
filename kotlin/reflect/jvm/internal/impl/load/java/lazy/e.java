package kotlin.reflect.jvm.internal.impl.load.java.lazy;

import i8.d;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.i;

public abstract class e {
    public static final i resolveAnnotations(g g0, d d0) {
        A.checkNotNullParameter(g0, "<this>");
        A.checkNotNullParameter(d0, "annotationsOwner");
        return new LazyJavaAnnotations(g0, d0, false, 4, null);
    }
}


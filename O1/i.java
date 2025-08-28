package o1;

import kotlin.jvm.internal.A;
import kotlin.reflect.d;

public abstract class i {
    public static final String getCanonicalName(d d0) {
        A.checkNotNullParameter(d0, "<this>");
        return d0.getQualifiedName();
    }
}


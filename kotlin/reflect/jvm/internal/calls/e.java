package kotlin.reflect.jvm.internal.calls;

import kotlin.jvm.internal.A;

public abstract class E {
    public static final int getArity(e e0) {
        A.checkNotNullParameter(e0, "<this>");
        return e0.getParameterTypes().size();
    }
}


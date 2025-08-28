package kotlin.reflect.jvm.internal.impl.util;

import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.L;

public abstract class i {
    public static String invoke(j j0, L l0) {
        A.checkNotNullParameter(l0, "functionDescriptor");
        return j0.check(l0) ? null : j0.getDescription();
    }
}


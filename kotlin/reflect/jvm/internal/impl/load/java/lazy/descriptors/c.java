package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.h0;

public abstract class c {
    public static final boolean isJavaField(h0 h00) {
        A.checkNotNullParameter(h00, "<this>");
        return h00.getGetter() == null;
    }
}


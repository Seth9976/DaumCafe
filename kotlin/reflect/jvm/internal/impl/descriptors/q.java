package kotlin.reflect.jvm.internal.impl.descriptors;

import kotlin.jvm.internal.A;

public abstract class Q {
    public static final boolean isFinalClass(f f0) {
        A.checkNotNullParameter(f0, "<this>");
        return f0.getModality() == Modality.FINAL && f0.getKind() != ClassKind.ENUM_CLASS;
    }
}


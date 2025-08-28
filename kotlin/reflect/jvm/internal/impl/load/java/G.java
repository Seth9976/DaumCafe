package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.m;
import kotlin.reflect.jvm.internal.impl.resolve.deprecation.DeprecationLevelValue;
import q8.b;

public final class g extends b {
    public g(m m0) {
        A.checkNotNullParameter(m0, "target");
        super();
    }

    @Override  // q8.a
    public DeprecationLevelValue getDeprecationLevel() {
        return DeprecationLevelValue.ERROR;
    }
}


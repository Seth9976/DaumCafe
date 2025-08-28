package kotlin.reflect.jvm.internal.impl.util;

import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.L;

public final class H extends K {
    public final int b;

    public H(int v) {
        super("must have exactly " + v + " value parameters", null);
        this.b = v;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.util.K
    public boolean check(L l0) {
        A.checkNotNullParameter(l0, "functionDescriptor");
        return l0.getValueParameters().size() == this.b;
    }
}


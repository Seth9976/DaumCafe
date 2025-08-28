package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import kotlin.reflect.jvm.internal.impl.descriptors.c;
import kotlin.reflect.jvm.internal.impl.utils.e;

public final class k implements e {
    public static final k INSTANCE;

    static {
        k.INSTANCE = new k();
    }

    public k() {
        super();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.utils.e
    public Iterable getNeighbors(Object object0) {
        return ((c)object0).getOriginal().getOverriddenDescriptors();
    }
}


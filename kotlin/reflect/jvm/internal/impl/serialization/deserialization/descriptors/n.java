package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import U7.a;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.storage.E;

public final class n extends b {
    public n(E e0, a a0) {
        A.checkNotNullParameter(e0, "storageManager");
        A.checkNotNullParameter(a0, "compute");
        super(e0, a0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.b
    public boolean isEmpty() {
        return false;
    }
}


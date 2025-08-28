package kotlin.reflect.jvm.internal.impl.descriptors;

import U7.l;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.reflect.jvm.internal.impl.storage.E;
import kotlin.reflect.jvm.internal.impl.types.checker.k;

public final class l0 {
    public l0(s s0) {
        super();
    }

    public final ScopesHolderForClass create(f f0, E e0, k k0, l l0) {
        A.checkNotNullParameter(f0, "classDescriptor");
        A.checkNotNullParameter(e0, "storageManager");
        A.checkNotNullParameter(k0, "kotlinTypeRefinerForOwnerModule");
        A.checkNotNullParameter(l0, "scopeFactory");
        return new ScopesHolderForClass(f0, e0, l0, k0, null);
    }
}


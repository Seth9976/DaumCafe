package s8;

import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.storage.E;
import kotlin.reflect.jvm.internal.impl.storage.v;

public final class b implements a {
    public final Iterable a;

    public b(E e0, Iterable iterable0) {
        A.checkNotNullParameter(e0, "storageManager");
        A.checkNotNullParameter(iterable0, "samWithReceiverResolvers");
        super();
        this.a = iterable0;
        ((v)e0).createCacheWithNullableValues();
    }
}


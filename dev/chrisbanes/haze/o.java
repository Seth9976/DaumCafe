package dev.chrisbanes.haze;

import androidx.collection.K;
import kotlin.jvm.internal.A;

public final class o extends K {
    public o(int v) {
        super(v);
    }

    @Override  // androidx.collection.K
    public final Object a(Object object0) {
        A.checkNotNullParameter(object0, "key");
        return null;
    }

    @Override  // androidx.collection.K
    public final void entryRemoved(boolean z, Object object0, Object object1, Object object2) {
        A.checkNotNullParameter(object0, "key");
        A.checkNotNullParameter(object1, "oldValue");
    }

    @Override  // androidx.collection.K
    public final int sizeOf(Object object0, Object object1) {
        A.checkNotNullParameter(object0, "key");
        A.checkNotNullParameter(object1, "value");
        return 1;
    }
}


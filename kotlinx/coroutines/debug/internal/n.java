package kotlinx.coroutines.debug.internal;

import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

public final class n extends WeakReference {
    public final int hash;

    public n(Object object0, ReferenceQueue referenceQueue0) {
        super(object0, referenceQueue0);
        this.hash = object0 == null ? 0 : object0.hashCode();
    }
}


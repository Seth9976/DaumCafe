package androidx.datastore.preferences.core;

import java.util.concurrent.atomic.AtomicBoolean;

public final class b {
    public final AtomicBoolean a;

    public b(boolean z) {
        super();
        this.a = new AtomicBoolean(z);
    }

    public final boolean get() {
        return this.a.get();
    }

    public final void set(boolean z) {
        this.a.set(z);
    }
}


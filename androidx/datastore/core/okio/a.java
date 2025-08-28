package androidx.datastore.core.okio;

import java.util.concurrent.atomic.AtomicBoolean;

public final class a {
    public final AtomicBoolean a;

    public a(boolean z) {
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


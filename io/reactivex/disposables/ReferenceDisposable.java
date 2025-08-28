package io.reactivex.disposables;

import io.reactivex.internal.functions.N;
import java.util.concurrent.atomic.AtomicReference;

abstract class ReferenceDisposable extends AtomicReference implements b {
    private static final long serialVersionUID = 0x5ABAC7DA20D0AE41L;

    public ReferenceDisposable(Object object0) {
        super(N.requireNonNull(object0, "value is null"));
    }

    @Override  // io.reactivex.disposables.b
    public final void dispose() {
        if(this.get() != null) {
            Object object0 = this.getAndSet(null);
            if(object0 != null) {
                this.onDisposed(object0);
            }
        }
    }

    @Override  // io.reactivex.disposables.b
    public final boolean isDisposed() {
        return this.get() == null;
    }

    public abstract void onDisposed(Object arg1);
}


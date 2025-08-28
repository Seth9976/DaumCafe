package io.reactivex.internal.operators.single;

import io.reactivex.disposables.b;
import java.util.concurrent.atomic.AtomicBoolean;
import v7.Q;

final class SingleCache.CacheDisposable extends AtomicBoolean implements b {
    final Q downstream;
    final c parent;
    private static final long serialVersionUID = 0x6848778996CDF194L;

    public SingleCache.CacheDisposable(Q q0, c c0) {
        super();
        this.downstream = q0;
        this.parent = c0;
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        if(this.compareAndSet(false, true)) {
            this.parent.c(this);
        }
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.get();
    }
}


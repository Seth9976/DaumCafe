package io.reactivex.internal.operators.maybe;

import io.reactivex.disposables.b;
import java.util.concurrent.atomic.AtomicReference;
import v7.t;

final class MaybeCache.CacheDisposable extends AtomicReference implements b {
    final t downstream;
    private static final long serialVersionUID = 0xAF9F345921498E0DL;

    public MaybeCache.CacheDisposable(t t0, d d0) {
        super(d0);
        this.downstream = t0;
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        d d0 = (d)this.getAndSet(null);
        if(d0 != null) {
            d0.a(this);
        }
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.get() == null;
    }
}


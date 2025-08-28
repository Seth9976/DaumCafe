package io.reactivex.internal.operators.completable;

import io.reactivex.disposables.b;
import java.util.concurrent.atomic.AtomicBoolean;
import v7.d;

final class CompletableCache.InnerCompletableCache extends AtomicBoolean implements b {
    final d downstream;
    private static final long serialVersionUID = 0x7C1C7632007DB36CL;

    public CompletableCache.InnerCompletableCache(e e0, d d0) {
        e.this = e0;
        super();
        this.downstream = d0;
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        if(this.compareAndSet(false, true)) {
            e.this.d(this);
        }
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.get();
    }
}


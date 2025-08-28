package io.reactivex.disposables;

import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicReference;

final class FutureDisposable extends AtomicReference implements b {
    private final boolean allowInterrupt;
    private static final long serialVersionUID = 0x5AD55FAD22D3C507L;

    public FutureDisposable(Future future0, boolean z) {
        super(future0);
        this.allowInterrupt = z;
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        Future future0 = (Future)this.getAndSet(null);
        if(future0 != null) {
            future0.cancel(this.allowInterrupt);
        }
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        Future future0 = (Future)this.get();
        return future0 == null || future0.isDone();
    }
}


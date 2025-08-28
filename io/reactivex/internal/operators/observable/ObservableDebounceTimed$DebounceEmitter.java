package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

final class ObservableDebounceTimed.DebounceEmitter extends AtomicReference implements b, Runnable {
    final long idx;
    final AtomicBoolean once;
    final g0 parent;
    private static final long serialVersionUID = 0x5E8933E4E0C30CF5L;
    final Object value;

    public ObservableDebounceTimed.DebounceEmitter(Object object0, long v, g0 g00) {
        super();
        this.once = new AtomicBoolean();
        this.value = object0;
        this.idx = v;
        this.parent = g00;
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        DisposableHelper.dispose(this);
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.get() == DisposableHelper.DISPOSED;
    }

    @Override
    public void run() {
        if(this.once.compareAndSet(false, true)) {
            g0 g00 = this.parent;
            Object object0 = this.value;
            if(this.idx == g00.h) {
                g00.b.onNext(object0);
                this.dispose();
            }
        }
    }

    public void setResource(b b0) {
        DisposableHelper.replace(this, b0);
    }
}


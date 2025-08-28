package io.reactivex.internal.operators.flowable;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicReference;

final class FlowableDebounceTimed.DebounceEmitter extends AtomicReference implements b, Runnable {
    final long idx;
    final AtomicBoolean once;
    final FlowableDebounceTimed.DebounceTimedSubscriber parent;
    private static final long serialVersionUID = 0x5E8933E4E0C30CF5L;
    final Object value;

    public FlowableDebounceTimed.DebounceEmitter(Object object0, long v, FlowableDebounceTimed.DebounceTimedSubscriber flowableDebounceTimed$DebounceTimedSubscriber0) {
        super();
        this.once = new AtomicBoolean();
        this.value = object0;
        this.idx = v;
        this.parent = flowableDebounceTimed$DebounceTimedSubscriber0;
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        DisposableHelper.dispose(this);
    }

    public void emit() {
        if(this.once.compareAndSet(false, true)) {
            this.parent.emit(this.idx, this.value, this);
        }
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.get() == DisposableHelper.DISPOSED;
    }

    @Override
    public void run() {
        this.emit();
    }

    public void setResource(b b0) {
        DisposableHelper.replace(this, b0);
    }
}


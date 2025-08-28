package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import java.util.concurrent.atomic.AtomicInteger;
import v7.H;

final class ObservableReplay.InnerDisposable extends AtomicInteger implements b {
    volatile boolean cancelled;
    final H child;
    Object index;
    final ObservableReplay.ReplayObserver parent;
    private static final long serialVersionUID = 0x25DD165F0E0E7417L;

    public ObservableReplay.InnerDisposable(ObservableReplay.ReplayObserver observableReplay$ReplayObserver0, H h0) {
        super();
        this.parent = observableReplay$ReplayObserver0;
        this.child = h0;
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        if(!this.cancelled) {
            this.cancelled = true;
            this.parent.remove(this);
            this.index = null;
        }
    }

    public Object index() {
        return this.index;
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.cancelled;
    }
}


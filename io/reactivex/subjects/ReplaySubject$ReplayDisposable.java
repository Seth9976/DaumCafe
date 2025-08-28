package io.reactivex.subjects;

import io.reactivex.disposables.b;
import java.util.concurrent.atomic.AtomicInteger;
import v7.H;

final class ReplaySubject.ReplayDisposable extends AtomicInteger implements b {
    volatile boolean cancelled;
    final H downstream;
    Object index;
    private static final long serialVersionUID = 0x679849349531B12L;
    final h state;

    public ReplaySubject.ReplayDisposable(H h0, h h1) {
        super();
        this.downstream = h0;
        this.state = h1;
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        if(!this.cancelled) {
            this.cancelled = true;
            this.state.d(this);
        }
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.cancelled;
    }
}


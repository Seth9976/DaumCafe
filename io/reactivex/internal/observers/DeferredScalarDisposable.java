package io.reactivex.internal.observers;

import F7.a;
import v7.H;

public class DeferredScalarDisposable extends BasicIntQueueDisposable {
    static final int DISPOSED = 4;
    static final int FUSED_CONSUMED = 0x20;
    static final int FUSED_EMPTY = 8;
    static final int FUSED_READY = 16;
    static final int TERMINATED = 2;
    protected final H downstream;
    private static final long serialVersionUID = 0xB3A36F07F1262B8FL;
    protected Object value;

    public DeferredScalarDisposable(H h0) {
        super();
        this.downstream = h0;
    }

    @Override  // io.reactivex.internal.observers.BasicIntQueueDisposable
    public final void clear() {
        this.lazySet(0x20);
        this.value = null;
    }

    public final void complete() {
        if((this.get() & 54) != 0) {
            return;
        }
        this.lazySet(2);
        this.downstream.onComplete();
    }

    public final void complete(Object object0) {
        int v = this.get();
        if((v & 54) != 0) {
            return;
        }
        H h0 = this.downstream;
        if(v == 8) {
            this.value = object0;
            this.lazySet(16);
            h0.onNext(null);
        }
        else {
            this.lazySet(2);
            h0.onNext(object0);
        }
        if(this.get() != 4) {
            h0.onComplete();
        }
    }

    @Override  // io.reactivex.internal.observers.BasicIntQueueDisposable
    public void dispose() {
        this.set(4);
        this.value = null;
    }

    public final void error(Throwable throwable0) {
        if((this.get() & 54) != 0) {
            a.onError(throwable0);
            return;
        }
        this.lazySet(2);
        this.downstream.onError(throwable0);
    }

    @Override  // io.reactivex.internal.observers.BasicIntQueueDisposable
    public final boolean isDisposed() {
        return this.get() == 4;
    }

    @Override  // io.reactivex.internal.observers.BasicIntQueueDisposable
    public final boolean isEmpty() {
        return this.get() != 16;
    }

    @Override  // io.reactivex.internal.observers.BasicIntQueueDisposable
    public final Object poll() {
        if(this.get() == 16) {
            Object object0 = this.value;
            this.value = null;
            this.lazySet(0x20);
            return object0;
        }
        return null;
    }

    @Override  // io.reactivex.internal.observers.BasicIntQueueDisposable
    public final int requestFusion(int v) {
        if((v & 2) != 0) {
            this.lazySet(8);
            return 2;
        }
        return 0;
    }

    public final boolean tryDispose() {
        return this.getAndSet(4) != 4;
    }
}


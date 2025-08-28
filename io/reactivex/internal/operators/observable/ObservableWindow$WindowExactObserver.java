package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.subjects.l;
import java.util.concurrent.atomic.AtomicInteger;
import v7.H;

final class ObservableWindow.WindowExactObserver extends AtomicInteger implements b, Runnable, H {
    volatile boolean cancelled;
    final int capacityHint;
    final long count;
    final H downstream;
    private static final long serialVersionUID = 0x982B5E6F490A8CF0L;
    long size;
    b upstream;
    l window;

    public ObservableWindow.WindowExactObserver(H h0, long v, int v1) {
        super();
        this.downstream = h0;
        this.count = v;
        this.capacityHint = v1;
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        this.cancelled = true;
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.cancelled;
    }

    @Override  // v7.H
    public void onComplete() {
        l l0 = this.window;
        if(l0 != null) {
            this.window = null;
            l0.onComplete();
        }
        this.downstream.onComplete();
    }

    @Override  // v7.H
    public void onError(Throwable throwable0) {
        l l0 = this.window;
        if(l0 != null) {
            this.window = null;
            l0.onError(throwable0);
        }
        this.downstream.onError(throwable0);
    }

    @Override  // v7.H
    public void onNext(Object object0) {
        l l0 = this.window;
        if(l0 == null && !this.cancelled) {
            l0 = l.create(this.capacityHint, this);
            this.window = l0;
            this.downstream.onNext(l0);
        }
        if(l0 != null) {
            l0.onNext(object0);
            long v = this.size + 1L;
            this.size = v;
            if(v >= this.count) {
                this.size = 0L;
                this.window = null;
                l0.onComplete();
                if(this.cancelled) {
                    this.upstream.dispose();
                }
            }
        }
    }

    @Override  // v7.H
    public void onSubscribe(b b0) {
        if(DisposableHelper.validate(this.upstream, b0)) {
            this.upstream = b0;
            this.downstream.onSubscribe(this);
        }
    }

    @Override
    public void run() {
        if(this.cancelled) {
            this.upstream.dispose();
        }
    }
}


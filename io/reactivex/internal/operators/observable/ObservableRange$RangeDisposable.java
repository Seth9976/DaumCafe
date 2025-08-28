package io.reactivex.internal.operators.observable;

import io.reactivex.internal.observers.BasicIntQueueDisposable;
import v7.H;

final class ObservableRange.RangeDisposable extends BasicIntQueueDisposable {
    final H downstream;
    final long end;
    boolean fused;
    long index;
    private static final long serialVersionUID = 0x580B77479F42190L;

    public ObservableRange.RangeDisposable(H h0, long v, long v1) {
        super();
        this.downstream = h0;
        this.index = v;
        this.end = v1;
    }

    @Override  // io.reactivex.internal.observers.BasicIntQueueDisposable
    public void clear() {
        this.index = this.end;
        this.lazySet(1);
    }

    @Override  // io.reactivex.internal.observers.BasicIntQueueDisposable
    public void dispose() {
        this.set(1);
    }

    @Override  // io.reactivex.internal.observers.BasicIntQueueDisposable
    public boolean isDisposed() {
        return this.get() != 0;
    }

    @Override  // io.reactivex.internal.observers.BasicIntQueueDisposable
    public boolean isEmpty() {
        return this.index == this.end;
    }

    public Integer poll() {
        long v = this.index;
        if(v != this.end) {
            this.index = v + 1L;
            return (int)v;
        }
        this.lazySet(1);
        return null;
    }

    @Override  // io.reactivex.internal.observers.BasicIntQueueDisposable
    public Object poll() {
        return this.poll();
    }

    @Override  // io.reactivex.internal.observers.BasicIntQueueDisposable
    public int requestFusion(int v) {
        if((v & 1) != 0) {
            this.fused = true;
            return 1;
        }
        return 0;
    }

    public void run() {
        if(this.fused) {
            return;
        }
        H h0 = this.downstream;
        long v = this.end;
        for(long v1 = this.index; v1 != v && this.get() == 0; ++v1) {
            h0.onNext(((int)v1));
        }
        if(this.get() == 0) {
            this.lazySet(1);
            h0.onComplete();
        }
    }
}


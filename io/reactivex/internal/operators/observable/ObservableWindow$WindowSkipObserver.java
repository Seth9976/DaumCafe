package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.subjects.l;
import java.util.ArrayDeque;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import v7.H;

final class ObservableWindow.WindowSkipObserver extends AtomicBoolean implements b, Runnable, H {
    volatile boolean cancelled;
    final int capacityHint;
    final long count;
    final H downstream;
    long firstEmission;
    long index;
    private static final long serialVersionUID = 0x2EB9E739D805FC76L;
    final long skip;
    b upstream;
    final ArrayDeque windows;
    final AtomicInteger wip;

    public ObservableWindow.WindowSkipObserver(H h0, long v, long v1, int v2) {
        super();
        this.wip = new AtomicInteger();
        this.downstream = h0;
        this.count = v;
        this.skip = v1;
        this.capacityHint = v2;
        this.windows = new ArrayDeque();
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
        ArrayDeque arrayDeque0 = this.windows;
        while(!arrayDeque0.isEmpty()) {
            ((l)arrayDeque0.poll()).onComplete();
        }
        this.downstream.onComplete();
    }

    @Override  // v7.H
    public void onError(Throwable throwable0) {
        ArrayDeque arrayDeque0 = this.windows;
        while(!arrayDeque0.isEmpty()) {
            ((l)arrayDeque0.poll()).onError(throwable0);
        }
        this.downstream.onError(throwable0);
    }

    @Override  // v7.H
    public void onNext(Object object0) {
        ArrayDeque arrayDeque0 = this.windows;
        long v = this.index;
        long v1 = this.skip;
        if(v % v1 == 0L && !this.cancelled) {
            this.wip.getAndIncrement();
            l l0 = l.create(this.capacityHint, this);
            arrayDeque0.offer(l0);
            this.downstream.onNext(l0);
        }
        long v2 = this.firstEmission + 1L;
        for(Object object1: arrayDeque0) {
            ((l)object1).onNext(object0);
        }
        if(v2 >= this.count) {
            ((l)arrayDeque0.poll()).onComplete();
            if(arrayDeque0.isEmpty() && this.cancelled) {
                this.upstream.dispose();
                return;
            }
            this.firstEmission = v2 - v1;
        }
        else {
            this.firstEmission = v2;
        }
        this.index = v + 1L;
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
        if(this.wip.decrementAndGet() == 0 && this.cancelled) {
            this.upstream.dispose();
        }
    }
}


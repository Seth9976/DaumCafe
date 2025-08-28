package io.reactivex.internal.operators.completable;

import io.reactivex.disposables.a;
import io.reactivex.disposables.b;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import v7.d;

final class CompletableMergeIterable.MergeCompletableObserver extends AtomicBoolean implements d {
    final d downstream;
    private static final long serialVersionUID = 0x94B7AF3059714A48L;
    final a set;
    final AtomicInteger wip;

    public CompletableMergeIterable.MergeCompletableObserver(d d0, a a0, AtomicInteger atomicInteger0) {
        super();
        this.downstream = d0;
        this.set = a0;
        this.wip = atomicInteger0;
    }

    @Override  // v7.d
    public void onComplete() {
        if(this.wip.decrementAndGet() == 0 && this.compareAndSet(false, true)) {
            this.downstream.onComplete();
        }
    }

    @Override  // v7.d
    public void onError(Throwable throwable0) {
        this.set.dispose();
        if(this.compareAndSet(false, true)) {
            this.downstream.onError(throwable0);
            return;
        }
        F7.a.onError(throwable0);
    }

    @Override  // v7.d
    public void onSubscribe(b b0) {
        this.set.add(b0);
    }
}


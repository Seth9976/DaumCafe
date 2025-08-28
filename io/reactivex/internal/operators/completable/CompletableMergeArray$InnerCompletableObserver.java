package io.reactivex.internal.operators.completable;

import io.reactivex.disposables.a;
import io.reactivex.disposables.b;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import v7.d;

final class CompletableMergeArray.InnerCompletableObserver extends AtomicInteger implements d {
    final d downstream;
    final AtomicBoolean once;
    private static final long serialVersionUID = -8360547806504310570L;
    final a set;

    public CompletableMergeArray.InnerCompletableObserver(d d0, AtomicBoolean atomicBoolean0, a a0, int v) {
        super();
        this.downstream = d0;
        this.once = atomicBoolean0;
        this.set = a0;
        this.lazySet(v);
    }

    @Override  // v7.d
    public void onComplete() {
        if(this.decrementAndGet() == 0 && this.once.compareAndSet(false, true)) {
            this.downstream.onComplete();
        }
    }

    @Override  // v7.d
    public void onError(Throwable throwable0) {
        this.set.dispose();
        if(this.once.compareAndSet(false, true)) {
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


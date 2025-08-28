package io.reactivex.internal.operators.completable;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.SequentialDisposable;
import java.util.concurrent.atomic.AtomicInteger;
import v7.d;
import v7.g;

final class CompletableConcatArray.ConcatInnerObserver extends AtomicInteger implements d {
    final d downstream;
    int index;
    final SequentialDisposable sd;
    private static final long serialVersionUID = -7965400327305809232L;
    final g[] sources;

    public CompletableConcatArray.ConcatInnerObserver(d d0, g[] arr_g) {
        super();
        this.downstream = d0;
        this.sources = arr_g;
        this.sd = new SequentialDisposable();
    }

    public void next() {
        if(this.sd.isDisposed()) {
            return;
        }
        if(this.getAndIncrement() != 0) {
            return;
        }
        g[] arr_g = this.sources;
        do {
            if(this.sd.isDisposed()) {
                return;
            }
            int v = this.index;
            this.index = v + 1;
            if(v == arr_g.length) {
                this.downstream.onComplete();
                return;
            }
            arr_g[v].subscribe(this);
        }
        while(this.decrementAndGet() != 0);
    }

    @Override  // v7.d
    public void onComplete() {
        this.next();
    }

    @Override  // v7.d
    public void onError(Throwable throwable0) {
        this.downstream.onError(throwable0);
    }

    @Override  // v7.d
    public void onSubscribe(b b0) {
        this.sd.replace(b0);
    }
}


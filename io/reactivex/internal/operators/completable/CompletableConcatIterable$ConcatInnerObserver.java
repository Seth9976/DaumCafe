package io.reactivex.internal.operators.completable;

import io.reactivex.disposables.b;
import io.reactivex.exceptions.c;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.functions.N;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicInteger;
import v7.d;
import v7.g;

final class CompletableConcatIterable.ConcatInnerObserver extends AtomicInteger implements d {
    final d downstream;
    final SequentialDisposable sd;
    private static final long serialVersionUID = -7965400327305809232L;
    final Iterator sources;

    public CompletableConcatIterable.ConcatInnerObserver(d d0, Iterator iterator0) {
        super();
        this.downstream = d0;
        this.sources = iterator0;
        this.sd = new SequentialDisposable();
    }

    public void next() {
        g g0;
        if(this.sd.isDisposed()) {
            return;
        }
        if(this.getAndIncrement() != 0) {
            return;
        }
        Iterator iterator0 = this.sources;
        do {
            if(this.sd.isDisposed()) {
                return;
            }
            try {
                if(!iterator0.hasNext()) {
                    goto label_13;
                }
                goto label_15;
            }
            catch(Throwable throwable0) {
                c.throwIfFatal(throwable0);
                this.downstream.onError(throwable0);
                return;
            }
        label_13:
            this.downstream.onComplete();
            return;
            try {
            label_15:
                Object object0 = iterator0.next();
                g0 = (g)N.requireNonNull(object0, "The CompletableSource returned is null");
            }
            catch(Throwable throwable1) {
                c.throwIfFatal(throwable1);
                this.downstream.onError(throwable1);
                return;
            }
            g0.subscribe(this);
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


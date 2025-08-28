package io.reactivex.internal.operators.observable;

import A7.d;
import io.reactivex.disposables.b;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.c;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.functions.M;
import java.util.concurrent.atomic.AtomicInteger;
import v7.F;
import v7.H;

final class ObservableRetryBiPredicate.RetryBiObserver extends AtomicInteger implements H {
    final H downstream;
    final d predicate;
    int retries;
    private static final long serialVersionUID = 0x9D7D8E56979D0010L;
    final F source;
    final SequentialDisposable upstream;

    public ObservableRetryBiPredicate.RetryBiObserver(H h0, d d0, SequentialDisposable sequentialDisposable0, F f0) {
        super();
        this.downstream = h0;
        this.upstream = sequentialDisposable0;
        this.source = f0;
        this.predicate = d0;
    }

    @Override  // v7.H
    public void onComplete() {
        this.downstream.onComplete();
    }

    @Override  // v7.H
    public void onError(Throwable throwable0) {
        try {
            int v = this.retries + 1;
            this.retries = v;
            if(!((M)this.predicate).test(v, throwable0)) {
                goto label_9;
            }
            goto label_11;
        }
        catch(Throwable throwable1) {
            c.throwIfFatal(throwable1);
            CompositeException compositeException0 = new CompositeException(new Throwable[]{throwable0, throwable1});
            this.downstream.onError(compositeException0);
            return;
        }
    label_9:
        this.downstream.onError(throwable0);
        return;
    label_11:
        this.subscribeNext();
    }

    @Override  // v7.H
    public void onNext(Object object0) {
        this.downstream.onNext(object0);
    }

    @Override  // v7.H
    public void onSubscribe(b b0) {
        this.upstream.replace(b0);
    }

    public void subscribeNext() {
        if(this.getAndIncrement() == 0) {
            int v = 1;
            while(true) {
                if(this.upstream.isDisposed()) {
                    return;
                }
                this.source.subscribe(this);
                v = this.addAndGet(-v);
                if(v == 0) {
                    break;
                }
            }
        }
    }
}


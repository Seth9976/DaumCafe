package io.reactivex.internal.operators.observable;

import A7.q;
import io.reactivex.disposables.b;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.c;
import io.reactivex.internal.disposables.SequentialDisposable;
import java.util.concurrent.atomic.AtomicInteger;
import v7.F;
import v7.H;

final class ObservableRetryPredicate.RepeatObserver extends AtomicInteger implements H {
    final H downstream;
    final q predicate;
    long remaining;
    private static final long serialVersionUID = 0x9D7D8E56979D0010L;
    final F source;
    final SequentialDisposable upstream;

    public ObservableRetryPredicate.RepeatObserver(H h0, long v, q q0, SequentialDisposable sequentialDisposable0, F f0) {
        super();
        this.downstream = h0;
        this.upstream = sequentialDisposable0;
        this.source = f0;
        this.predicate = q0;
        this.remaining = v;
    }

    @Override  // v7.H
    public void onComplete() {
        this.downstream.onComplete();
    }

    @Override  // v7.H
    public void onError(Throwable throwable0) {
        long v = this.remaining;
        if(v != 0x7FFFFFFFFFFFFFFFL) {
            this.remaining = v - 1L;
        }
        if(v == 0L) {
            this.downstream.onError(throwable0);
            return;
        }
        try {
            if(!this.predicate.test(throwable0)) {
                goto label_13;
            }
            goto label_15;
        }
        catch(Throwable throwable1) {
            c.throwIfFatal(throwable1);
            CompositeException compositeException0 = new CompositeException(new Throwable[]{throwable0, throwable1});
            this.downstream.onError(compositeException0);
            return;
        }
    label_13:
        this.downstream.onError(throwable0);
        return;
    label_15:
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


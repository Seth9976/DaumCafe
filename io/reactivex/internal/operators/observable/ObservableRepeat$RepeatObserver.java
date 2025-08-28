package io.reactivex.internal.operators.observable;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.SequentialDisposable;
import java.util.concurrent.atomic.AtomicInteger;
import v7.F;
import v7.H;

final class ObservableRepeat.RepeatObserver extends AtomicInteger implements H {
    final H downstream;
    long remaining;
    final SequentialDisposable sd;
    private static final long serialVersionUID = 0x9D7D8E56979D0010L;
    final F source;

    public ObservableRepeat.RepeatObserver(H h0, long v, SequentialDisposable sequentialDisposable0, F f0) {
        super();
        this.downstream = h0;
        this.sd = sequentialDisposable0;
        this.source = f0;
        this.remaining = v;
    }

    @Override  // v7.H
    public void onComplete() {
        long v = this.remaining;
        if(v != 0x7FFFFFFFFFFFFFFFL) {
            this.remaining = v - 1L;
        }
        if(v != 0L) {
            this.subscribeNext();
            return;
        }
        this.downstream.onComplete();
    }

    @Override  // v7.H
    public void onError(Throwable throwable0) {
        this.downstream.onError(throwable0);
    }

    @Override  // v7.H
    public void onNext(Object object0) {
        this.downstream.onNext(object0);
    }

    @Override  // v7.H
    public void onSubscribe(b b0) {
        this.sd.replace(b0);
    }

    public void subscribeNext() {
        if(this.getAndIncrement() == 0) {
            int v = 1;
            while(true) {
                if(this.sd.isDisposed()) {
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


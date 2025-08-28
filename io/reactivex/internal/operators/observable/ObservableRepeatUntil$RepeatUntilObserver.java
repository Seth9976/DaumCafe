package io.reactivex.internal.operators.observable;

import A7.e;
import io.reactivex.disposables.b;
import io.reactivex.exceptions.c;
import io.reactivex.internal.disposables.SequentialDisposable;
import java.util.concurrent.atomic.AtomicInteger;
import v7.F;
import v7.H;

final class ObservableRepeatUntil.RepeatUntilObserver extends AtomicInteger implements H {
    final H downstream;
    private static final long serialVersionUID = 0x9D7D8E56979D0010L;
    final F source;
    final e stop;
    final SequentialDisposable upstream;

    public ObservableRepeatUntil.RepeatUntilObserver(H h0, e e0, SequentialDisposable sequentialDisposable0, F f0) {
        super();
        this.downstream = h0;
        this.upstream = sequentialDisposable0;
        this.source = f0;
        this.stop = e0;
    }

    @Override  // v7.H
    public void onComplete() {
        try {
            if(this.stop.getAsBoolean()) {
                goto label_6;
            }
            goto label_8;
        }
        catch(Throwable throwable0) {
            c.throwIfFatal(throwable0);
            this.downstream.onError(throwable0);
            return;
        }
    label_6:
        this.downstream.onComplete();
        return;
    label_8:
        this.subscribeNext();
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
        this.upstream.replace(b0);
    }

    public void subscribeNext() {
        if(this.getAndIncrement() == 0) {
            int v = 1;
            while(true) {
                this.source.subscribe(this);
                v = this.addAndGet(-v);
                if(v == 0) {
                    break;
                }
            }
        }
    }
}


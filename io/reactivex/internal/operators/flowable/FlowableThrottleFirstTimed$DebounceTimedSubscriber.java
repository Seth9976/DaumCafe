package io.reactivex.internal.operators.flowable;

import F7.a;
import io.reactivex.disposables.b;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import oe.c;
import oe.d;
import v7.L;
import v7.o;

final class FlowableThrottleFirstTimed.DebounceTimedSubscriber extends AtomicLong implements Runnable, d, o {
    boolean done;
    final c downstream;
    volatile boolean gate;
    private static final long serialVersionUID = 0x81ACEF5E091EC624L;
    final long timeout;
    final SequentialDisposable timer;
    final TimeUnit unit;
    d upstream;
    final L worker;

    public FlowableThrottleFirstTimed.DebounceTimedSubscriber(c c0, long v, TimeUnit timeUnit0, L l0) {
        super();
        this.timer = new SequentialDisposable();
        this.downstream = c0;
        this.timeout = v;
        this.unit = timeUnit0;
        this.worker = l0;
    }

    @Override  // oe.d
    public void cancel() {
        this.upstream.cancel();
        this.worker.dispose();
    }

    @Override  // v7.o
    public void onComplete() {
        if(this.done) {
            return;
        }
        this.done = true;
        this.downstream.onComplete();
        this.worker.dispose();
    }

    @Override  // v7.o
    public void onError(Throwable throwable0) {
        if(this.done) {
            a.onError(throwable0);
            return;
        }
        this.done = true;
        this.downstream.onError(throwable0);
        this.worker.dispose();
    }

    @Override  // v7.o
    public void onNext(Object object0) {
        if(this.done) {
            return;
        }
        if(!this.gate) {
            this.gate = true;
            if(this.get() != 0L) {
                this.downstream.onNext(object0);
                io.reactivex.internal.util.c.produced(this, 1L);
                b b0 = (b)this.timer.get();
                if(b0 != null) {
                    b0.dispose();
                }
                b b1 = this.worker.schedule(this, this.timeout, this.unit);
                this.timer.replace(b1);
                return;
            }
            this.done = true;
            this.cancel();
            MissingBackpressureException missingBackpressureException0 = new MissingBackpressureException("Could not deliver value due to lack of requests");
            this.downstream.onError(missingBackpressureException0);
        }
    }

    @Override  // v7.o
    public void onSubscribe(d d0) {
        if(SubscriptionHelper.validate(this.upstream, d0)) {
            this.upstream = d0;
            this.downstream.onSubscribe(this);
            d0.request(0x7FFFFFFFFFFFFFFFL);
        }
    }

    @Override  // oe.d
    public void request(long v) {
        if(SubscriptionHelper.validate(v)) {
            io.reactivex.internal.util.c.add(this, v);
        }
    }

    @Override
    public void run() {
        this.gate = false;
    }
}


package io.reactivex.internal.operators.flowable;

import io.reactivex.disposables.b;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import oe.c;
import oe.d;
import v7.M;
import v7.o;

abstract class FlowableSampleTimed.SampleTimedSubscriber extends AtomicReference implements Runnable, d, o {
    final c downstream;
    final long period;
    final AtomicLong requested;
    final M scheduler;
    private static final long serialVersionUID = 0xCF2EF70693764EADL;
    final SequentialDisposable timer;
    final TimeUnit unit;
    d upstream;

    public FlowableSampleTimed.SampleTimedSubscriber(c c0, long v, TimeUnit timeUnit0, M m0) {
        super();
        this.requested = new AtomicLong();
        this.timer = new SequentialDisposable();
        this.downstream = c0;
        this.period = v;
        this.unit = timeUnit0;
        this.scheduler = m0;
    }

    @Override  // oe.d
    public void cancel() {
        this.cancelTimer();
        this.upstream.cancel();
    }

    public void cancelTimer() {
        DisposableHelper.dispose(this.timer);
    }

    public abstract void complete();

    public void emit() {
        Object object0 = this.getAndSet(null);
        if(object0 != null) {
            if(this.requested.get() != 0L) {
                this.downstream.onNext(object0);
                io.reactivex.internal.util.c.produced(this.requested, 1L);
                return;
            }
            this.cancel();
            MissingBackpressureException missingBackpressureException0 = new MissingBackpressureException("Couldn\'t emit value due to lack of requests!");
            this.downstream.onError(missingBackpressureException0);
        }
    }

    @Override  // v7.o
    public void onComplete() {
        this.cancelTimer();
        this.complete();
    }

    @Override  // v7.o
    public void onError(Throwable throwable0) {
        this.cancelTimer();
        this.downstream.onError(throwable0);
    }

    @Override  // v7.o
    public void onNext(Object object0) {
        this.lazySet(object0);
    }

    @Override  // v7.o
    public void onSubscribe(d d0) {
        if(SubscriptionHelper.validate(this.upstream, d0)) {
            this.upstream = d0;
            this.downstream.onSubscribe(this);
            b b0 = this.scheduler.schedulePeriodicallyDirect(this, this.period, this.period, this.unit);
            this.timer.replace(b0);
            d0.request(0x7FFFFFFFFFFFFFFFL);
        }
    }

    @Override  // oe.d
    public void request(long v) {
        if(SubscriptionHelper.validate(v)) {
            io.reactivex.internal.util.c.add(this.requested, v);
        }
    }
}


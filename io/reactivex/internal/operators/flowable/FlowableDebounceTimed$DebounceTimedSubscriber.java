package io.reactivex.internal.operators.flowable;

import F7.a;
import io.reactivex.disposables.b;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import oe.c;
import oe.d;
import v7.L;
import v7.o;

final class FlowableDebounceTimed.DebounceTimedSubscriber extends AtomicLong implements d, o {
    boolean done;
    final c downstream;
    volatile long index;
    private static final long serialVersionUID = 0x81ACEF5E091EC624L;
    final long timeout;
    b timer;
    final TimeUnit unit;
    d upstream;
    final L worker;

    public FlowableDebounceTimed.DebounceTimedSubscriber(c c0, long v, TimeUnit timeUnit0, L l0) {
        super();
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

    public void emit(long v, Object object0, FlowableDebounceTimed.DebounceEmitter flowableDebounceTimed$DebounceEmitter0) {
        if(v == this.index) {
            if(this.get() != 0L) {
                this.downstream.onNext(object0);
                io.reactivex.internal.util.c.produced(this, 1L);
                flowableDebounceTimed$DebounceEmitter0.dispose();
                return;
            }
            this.cancel();
            MissingBackpressureException missingBackpressureException0 = new MissingBackpressureException("Could not deliver value due to lack of requests");
            this.downstream.onError(missingBackpressureException0);
        }
    }

    @Override  // v7.o
    public void onComplete() {
        if(this.done) {
            return;
        }
        this.done = true;
        b b0 = this.timer;
        if(b0 != null) {
            b0.dispose();
        }
        if(((FlowableDebounceTimed.DebounceEmitter)b0) != null) {
            ((FlowableDebounceTimed.DebounceEmitter)b0).emit();
        }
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
        b b0 = this.timer;
        if(b0 != null) {
            b0.dispose();
        }
        this.downstream.onError(throwable0);
        this.worker.dispose();
    }

    @Override  // v7.o
    public void onNext(Object object0) {
        if(this.done) {
            return;
        }
        long v = this.index + 1L;
        this.index = v;
        b b0 = this.timer;
        if(b0 != null) {
            b0.dispose();
        }
        FlowableDebounceTimed.DebounceEmitter flowableDebounceTimed$DebounceEmitter0 = new FlowableDebounceTimed.DebounceEmitter(object0, v, this);
        this.timer = flowableDebounceTimed$DebounceEmitter0;
        flowableDebounceTimed$DebounceEmitter0.setResource(this.worker.schedule(flowableDebounceTimed$DebounceEmitter0, this.timeout, this.unit));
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
}


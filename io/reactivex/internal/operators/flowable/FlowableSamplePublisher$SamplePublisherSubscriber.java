package io.reactivex.internal.operators.flowable;

import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import oe.b;
import oe.c;
import oe.d;
import v7.o;

abstract class FlowableSamplePublisher.SamplePublisherSubscriber extends AtomicReference implements d, o {
    final c downstream;
    final AtomicReference other;
    final AtomicLong requested;
    final b sampler;
    private static final long serialVersionUID = 0xCF2EF70693764EADL;
    d upstream;

    public FlowableSamplePublisher.SamplePublisherSubscriber(c c0, b b0) {
        super();
        this.requested = new AtomicLong();
        this.other = new AtomicReference();
        this.downstream = c0;
        this.sampler = b0;
    }

    @Override  // oe.d
    public void cancel() {
        SubscriptionHelper.cancel(this.other);
        this.upstream.cancel();
    }

    public void complete() {
        this.upstream.cancel();
        this.completion();
    }

    public abstract void completion();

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

    public void error(Throwable throwable0) {
        this.upstream.cancel();
        this.downstream.onError(throwable0);
    }

    @Override  // v7.o
    public void onComplete() {
        SubscriptionHelper.cancel(this.other);
        this.completion();
    }

    @Override  // v7.o
    public void onError(Throwable throwable0) {
        SubscriptionHelper.cancel(this.other);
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
            if(this.other.get() == null) {
                P2 p20 = new P2(this);
                this.sampler.subscribe(p20);
                d0.request(0x7FFFFFFFFFFFFFFFL);
            }
        }
    }

    @Override  // oe.d
    public void request(long v) {
        if(SubscriptionHelper.validate(v)) {
            io.reactivex.internal.util.c.add(this.requested, v);
        }
    }

    public abstract void run();

    public void setOther(d d0) {
        SubscriptionHelper.setOnce(this.other, d0, 0x7FFFFFFFFFFFFFFFL);
    }
}


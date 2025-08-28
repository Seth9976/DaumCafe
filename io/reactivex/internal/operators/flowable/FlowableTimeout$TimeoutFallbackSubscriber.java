package io.reactivex.internal.operators.flowable;

import F7.a;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.functions.N;
import io.reactivex.internal.subscriptions.SubscriptionArbiter;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import oe.b;
import oe.c;
import oe.d;
import v7.o;

final class FlowableTimeout.TimeoutFallbackSubscriber extends SubscriptionArbiter implements G3, o {
    long consumed;
    final c downstream;
    b fallback;
    final AtomicLong index;
    final A7.o itemTimeoutIndicator;
    private static final long serialVersionUID = 3764492702657003550L;
    final SequentialDisposable task;
    final AtomicReference upstream;

    public FlowableTimeout.TimeoutFallbackSubscriber(c c0, A7.o o0, b b0) {
        super(true);
        this.downstream = c0;
        this.itemTimeoutIndicator = o0;
        this.task = new SequentialDisposable();
        this.upstream = new AtomicReference();
        this.fallback = b0;
        this.index = new AtomicLong();
    }

    @Override  // io.reactivex.internal.subscriptions.SubscriptionArbiter
    public void cancel() {
        super.cancel();
        this.task.dispose();
    }

    @Override  // v7.o
    public void onComplete() {
        if(this.index.getAndSet(0x7FFFFFFFFFFFFFFFL) != 0x7FFFFFFFFFFFFFFFL) {
            this.task.dispose();
            this.downstream.onComplete();
            this.task.dispose();
        }
    }

    @Override  // v7.o
    public void onError(Throwable throwable0) {
        if(this.index.getAndSet(0x7FFFFFFFFFFFFFFFL) != 0x7FFFFFFFFFFFFFFFL) {
            this.task.dispose();
            this.downstream.onError(throwable0);
            this.task.dispose();
            return;
        }
        a.onError(throwable0);
    }

    @Override  // v7.o
    public void onNext(Object object0) {
        b b1;
        long v = this.index.get();
        if(v != 0x7FFFFFFFFFFFFFFFL && this.index.compareAndSet(v, v + 1L)) {
            io.reactivex.disposables.b b0 = (io.reactivex.disposables.b)this.task.get();
            if(b0 != null) {
                b0.dispose();
            }
            ++this.consumed;
            this.downstream.onNext(object0);
            try {
                b1 = (b)N.requireNonNull(this.itemTimeoutIndicator.apply(object0), "The itemTimeoutIndicator returned a null Publisher.");
            }
            catch(Throwable throwable0) {
                io.reactivex.exceptions.c.throwIfFatal(throwable0);
                ((d)this.upstream.get()).cancel();
                this.index.getAndSet(0x7FFFFFFFFFFFFFFFL);
                this.downstream.onError(throwable0);
                return;
            }
            FlowableTimeout.TimeoutConsumer flowableTimeout$TimeoutConsumer0 = new FlowableTimeout.TimeoutConsumer(v + 1L, this);
            if(this.task.replace(flowableTimeout$TimeoutConsumer0)) {
                b1.subscribe(flowableTimeout$TimeoutConsumer0);
            }
        }
    }

    @Override  // v7.o
    public void onSubscribe(d d0) {
        if(SubscriptionHelper.setOnce(this.upstream, d0)) {
            this.setSubscription(d0);
        }
    }

    @Override  // io.reactivex.internal.operators.flowable.G3
    public void onTimeout(long v) {
        if(this.index.compareAndSet(v, 0x7FFFFFFFFFFFFFFFL)) {
            SubscriptionHelper.cancel(this.upstream);
            b b0 = this.fallback;
            this.fallback = null;
            long v1 = this.consumed;
            if(v1 != 0L) {
                this.produced(v1);
            }
            b0.subscribe(new I3(this.downstream, this));
        }
    }

    @Override  // io.reactivex.internal.operators.flowable.G3
    public void onTimeoutError(long v, Throwable throwable0) {
        if(this.index.compareAndSet(v, 0x7FFFFFFFFFFFFFFFL)) {
            SubscriptionHelper.cancel(this.upstream);
            this.downstream.onError(throwable0);
            return;
        }
        a.onError(throwable0);
    }

    public void startFirstTimeout(b b0) {
        if(b0 != null) {
            FlowableTimeout.TimeoutConsumer flowableTimeout$TimeoutConsumer0 = new FlowableTimeout.TimeoutConsumer(0L, this);
            if(this.task.replace(flowableTimeout$TimeoutConsumer0)) {
                b0.subscribe(flowableTimeout$TimeoutConsumer0);
            }
        }
    }
}


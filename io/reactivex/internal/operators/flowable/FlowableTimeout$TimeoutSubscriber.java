package io.reactivex.internal.operators.flowable;

import F7.a;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.functions.N;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import oe.b;
import oe.c;
import oe.d;
import v7.o;

final class FlowableTimeout.TimeoutSubscriber extends AtomicLong implements G3, d, o {
    final c downstream;
    final A7.o itemTimeoutIndicator;
    final AtomicLong requested;
    private static final long serialVersionUID = 3764492702657003550L;
    final SequentialDisposable task;
    final AtomicReference upstream;

    public FlowableTimeout.TimeoutSubscriber(c c0, A7.o o0) {
        super();
        this.downstream = c0;
        this.itemTimeoutIndicator = o0;
        this.task = new SequentialDisposable();
        this.upstream = new AtomicReference();
        this.requested = new AtomicLong();
    }

    @Override  // oe.d
    public void cancel() {
        SubscriptionHelper.cancel(this.upstream);
        this.task.dispose();
    }

    @Override  // v7.o
    public void onComplete() {
        if(this.getAndSet(0x7FFFFFFFFFFFFFFFL) != 0x7FFFFFFFFFFFFFFFL) {
            this.task.dispose();
            this.downstream.onComplete();
        }
    }

    @Override  // v7.o
    public void onError(Throwable throwable0) {
        if(this.getAndSet(0x7FFFFFFFFFFFFFFFL) != 0x7FFFFFFFFFFFFFFFL) {
            this.task.dispose();
            this.downstream.onError(throwable0);
            return;
        }
        a.onError(throwable0);
    }

    @Override  // v7.o
    public void onNext(Object object0) {
        b b1;
        long v = this.get();
        if(v != 0x7FFFFFFFFFFFFFFFL && this.compareAndSet(v, v + 1L)) {
            io.reactivex.disposables.b b0 = (io.reactivex.disposables.b)this.task.get();
            if(b0 != null) {
                b0.dispose();
            }
            this.downstream.onNext(object0);
            try {
                b1 = (b)N.requireNonNull(this.itemTimeoutIndicator.apply(object0), "The itemTimeoutIndicator returned a null Publisher.");
            }
            catch(Throwable throwable0) {
                io.reactivex.exceptions.c.throwIfFatal(throwable0);
                ((d)this.upstream.get()).cancel();
                this.getAndSet(0x7FFFFFFFFFFFFFFFL);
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
        SubscriptionHelper.deferredSetOnce(this.upstream, this.requested, d0);
    }

    @Override  // io.reactivex.internal.operators.flowable.G3
    public void onTimeout(long v) {
        if(this.compareAndSet(v, 0x7FFFFFFFFFFFFFFFL)) {
            SubscriptionHelper.cancel(this.upstream);
            TimeoutException timeoutException0 = new TimeoutException();
            this.downstream.onError(timeoutException0);
        }
    }

    @Override  // io.reactivex.internal.operators.flowable.G3
    public void onTimeoutError(long v, Throwable throwable0) {
        if(this.compareAndSet(v, 0x7FFFFFFFFFFFFFFFL)) {
            SubscriptionHelper.cancel(this.upstream);
            this.downstream.onError(throwable0);
            return;
        }
        a.onError(throwable0);
    }

    @Override  // oe.d
    public void request(long v) {
        SubscriptionHelper.deferredRequest(this.upstream, this.requested, v);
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


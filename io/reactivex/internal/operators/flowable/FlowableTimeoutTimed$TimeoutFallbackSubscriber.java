package io.reactivex.internal.operators.flowable;

import F7.a;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.subscriptions.SubscriptionArbiter;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import oe.b;
import oe.c;
import oe.d;
import v7.L;
import v7.o;

final class FlowableTimeoutTimed.TimeoutFallbackSubscriber extends SubscriptionArbiter implements J3, o {
    long consumed;
    final c downstream;
    b fallback;
    final AtomicLong index;
    private static final long serialVersionUID = 3764492702657003550L;
    final SequentialDisposable task;
    final long timeout;
    final TimeUnit unit;
    final AtomicReference upstream;
    final L worker;

    public FlowableTimeoutTimed.TimeoutFallbackSubscriber(c c0, long v, TimeUnit timeUnit0, L l0, b b0) {
        super(true);
        this.downstream = c0;
        this.timeout = v;
        this.unit = timeUnit0;
        this.worker = l0;
        this.fallback = b0;
        this.task = new SequentialDisposable();
        this.upstream = new AtomicReference();
        this.index = new AtomicLong();
    }

    @Override  // io.reactivex.internal.subscriptions.SubscriptionArbiter
    public void cancel() {
        super.cancel();
        this.worker.dispose();
    }

    @Override  // v7.o
    public void onComplete() {
        if(this.index.getAndSet(0x7FFFFFFFFFFFFFFFL) != 0x7FFFFFFFFFFFFFFFL) {
            this.task.dispose();
            this.downstream.onComplete();
            this.worker.dispose();
        }
    }

    @Override  // v7.o
    public void onError(Throwable throwable0) {
        if(this.index.getAndSet(0x7FFFFFFFFFFFFFFFL) != 0x7FFFFFFFFFFFFFFFL) {
            this.task.dispose();
            this.downstream.onError(throwable0);
            this.worker.dispose();
            return;
        }
        a.onError(throwable0);
    }

    @Override  // v7.o
    public void onNext(Object object0) {
        long v = this.index.get();
        if(v != 0x7FFFFFFFFFFFFFFFL && this.index.compareAndSet(v, v + 1L)) {
            ((io.reactivex.disposables.b)this.task.get()).dispose();
            ++this.consumed;
            this.downstream.onNext(object0);
            this.startTimeout(v + 1L);
        }
    }

    @Override  // v7.o
    public void onSubscribe(d d0) {
        if(SubscriptionHelper.setOnce(this.upstream, d0)) {
            this.setSubscription(d0);
        }
    }

    @Override  // io.reactivex.internal.operators.flowable.J3
    public void onTimeout(long v) {
        if(this.index.compareAndSet(v, 0x7FFFFFFFFFFFFFFFL)) {
            SubscriptionHelper.cancel(this.upstream);
            long v1 = this.consumed;
            if(v1 != 0L) {
                this.produced(v1);
            }
            b b0 = this.fallback;
            this.fallback = null;
            b0.subscribe(new I3(this.downstream, this));
            this.worker.dispose();
        }
    }

    public void startTimeout(long v) {
        K3 k30 = new K3(v, this);
        io.reactivex.disposables.b b0 = this.worker.schedule(k30, this.timeout, this.unit);
        this.task.replace(b0);
    }
}


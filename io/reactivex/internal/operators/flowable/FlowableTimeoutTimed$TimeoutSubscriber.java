package io.reactivex.internal.operators.flowable;

import F7.a;
import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.SequentialDisposable;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.h;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import oe.c;
import oe.d;
import v7.L;
import v7.o;

final class FlowableTimeoutTimed.TimeoutSubscriber extends AtomicLong implements J3, d, o {
    final c downstream;
    final AtomicLong requested;
    private static final long serialVersionUID = 3764492702657003550L;
    final SequentialDisposable task;
    final long timeout;
    final TimeUnit unit;
    final AtomicReference upstream;
    final L worker;

    public FlowableTimeoutTimed.TimeoutSubscriber(c c0, long v, TimeUnit timeUnit0, L l0) {
        super();
        this.downstream = c0;
        this.timeout = v;
        this.unit = timeUnit0;
        this.worker = l0;
        this.task = new SequentialDisposable();
        this.upstream = new AtomicReference();
        this.requested = new AtomicLong();
    }

    @Override  // oe.d
    public void cancel() {
        SubscriptionHelper.cancel(this.upstream);
        this.worker.dispose();
    }

    @Override  // v7.o
    public void onComplete() {
        if(this.getAndSet(0x7FFFFFFFFFFFFFFFL) != 0x7FFFFFFFFFFFFFFFL) {
            this.task.dispose();
            this.downstream.onComplete();
            this.worker.dispose();
        }
    }

    @Override  // v7.o
    public void onError(Throwable throwable0) {
        if(this.getAndSet(0x7FFFFFFFFFFFFFFFL) != 0x7FFFFFFFFFFFFFFFL) {
            this.task.dispose();
            this.downstream.onError(throwable0);
            this.worker.dispose();
            return;
        }
        a.onError(throwable0);
    }

    @Override  // v7.o
    public void onNext(Object object0) {
        long v = this.get();
        if(v != 0x7FFFFFFFFFFFFFFFL && this.compareAndSet(v, v + 1L)) {
            ((b)this.task.get()).dispose();
            this.downstream.onNext(object0);
            this.startTimeout(v + 1L);
        }
    }

    @Override  // v7.o
    public void onSubscribe(d d0) {
        SubscriptionHelper.deferredSetOnce(this.upstream, this.requested, d0);
    }

    @Override  // io.reactivex.internal.operators.flowable.J3
    public void onTimeout(long v) {
        if(this.compareAndSet(v, 0x7FFFFFFFFFFFFFFFL)) {
            SubscriptionHelper.cancel(this.upstream);
            TimeoutException timeoutException0 = new TimeoutException(h.timeoutMessage(this.timeout, this.unit));
            this.downstream.onError(timeoutException0);
            this.worker.dispose();
        }
    }

    @Override  // oe.d
    public void request(long v) {
        SubscriptionHelper.deferredRequest(this.upstream, this.requested, v);
    }

    public void startTimeout(long v) {
        K3 k30 = new K3(v, this);
        b b0 = this.worker.schedule(k30, this.timeout, this.unit);
        this.task.replace(b0);
    }
}


package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import oe.b;
import oe.c;
import oe.d;
import v7.L;
import v7.o;

final class FlowableSubscribeOn.SubscribeOnSubscriber extends AtomicReference implements Runnable, d, o {
    final c downstream;
    final boolean nonScheduledRequests;
    final AtomicLong requested;
    private static final long serialVersionUID = 0x70559C6A66BE0138L;
    b source;
    final AtomicReference upstream;
    final L worker;

    public FlowableSubscribeOn.SubscribeOnSubscriber(c c0, L l0, b b0, boolean z) {
        super();
        this.downstream = c0;
        this.worker = l0;
        this.source = b0;
        this.upstream = new AtomicReference();
        this.requested = new AtomicLong();
        this.nonScheduledRequests = !z;
    }

    @Override  // oe.d
    public void cancel() {
        SubscriptionHelper.cancel(this.upstream);
        this.worker.dispose();
    }

    @Override  // v7.o
    public void onComplete() {
        this.downstream.onComplete();
        this.worker.dispose();
    }

    @Override  // v7.o
    public void onError(Throwable throwable0) {
        this.downstream.onError(throwable0);
        this.worker.dispose();
    }

    @Override  // v7.o
    public void onNext(Object object0) {
        this.downstream.onNext(object0);
    }

    @Override  // v7.o
    public void onSubscribe(d d0) {
        if(SubscriptionHelper.setOnce(this.upstream, d0)) {
            long v = this.requested.getAndSet(0L);
            if(v != 0L) {
                this.requestUpstream(v, d0);
            }
        }
    }

    @Override  // oe.d
    public void request(long v) {
        if(SubscriptionHelper.validate(v)) {
            d d0 = (d)this.upstream.get();
            if(d0 != null) {
                this.requestUpstream(v, d0);
                return;
            }
            io.reactivex.internal.util.c.add(this.requested, v);
            d d1 = (d)this.upstream.get();
            if(d1 != null) {
                long v1 = this.requested.getAndSet(0L);
                if(v1 != 0L) {
                    this.requestUpstream(v1, d1);
                }
            }
        }
    }

    public void requestUpstream(long v, d d0) {
        if(!this.nonScheduledRequests && Thread.currentThread() != this.get()) {
            n3 n30 = new n3(v, d0);
            this.worker.schedule(n30);
            return;
        }
        d0.request(v);
    }

    @Override
    public void run() {
        this.lazySet(Thread.currentThread());
        b b0 = this.source;
        this.source = null;
        b0.subscribe(this);
    }
}


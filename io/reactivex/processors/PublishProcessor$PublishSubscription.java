package io.reactivex.processors;

import F7.a;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;
import oe.c;
import oe.d;

final class PublishProcessor.PublishSubscription extends AtomicLong implements d {
    final c downstream;
    final e parent;
    private static final long serialVersionUID = 0x3171D4005EBF93FEL;

    public PublishProcessor.PublishSubscription(c c0, e e0) {
        super();
        this.downstream = c0;
        this.parent = e0;
    }

    @Override  // oe.d
    public void cancel() {
        if(this.getAndSet(0x8000000000000000L) != 0x8000000000000000L) {
            this.parent.e(this);
        }
    }

    public boolean isCancelled() {
        return this.get() == 0x8000000000000000L;
    }

    public boolean isFull() {
        return this.get() == 0L;
    }

    public void onComplete() {
        if(this.get() != 0x8000000000000000L) {
            this.downstream.onComplete();
        }
    }

    public void onError(Throwable throwable0) {
        if(this.get() != 0x8000000000000000L) {
            this.downstream.onError(throwable0);
            return;
        }
        a.onError(throwable0);
    }

    public void onNext(Object object0) {
        long v = this.get();
        if(v == 0x8000000000000000L) {
            return;
        }
        if(v != 0L) {
            this.downstream.onNext(object0);
            io.reactivex.internal.util.c.producedCancel(this, 1L);
            return;
        }
        this.cancel();
        MissingBackpressureException missingBackpressureException0 = new MissingBackpressureException("Could not emit value due to lack of requests");
        this.downstream.onError(missingBackpressureException0);
    }

    @Override  // oe.d
    public void request(long v) {
        if(SubscriptionHelper.validate(v)) {
            io.reactivex.internal.util.c.addCancel(this, v);
        }
    }
}


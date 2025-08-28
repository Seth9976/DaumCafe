package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;
import oe.c;
import oe.d;

final class FlowablePublishMulticast.MulticastSubscription extends AtomicLong implements d {
    final c downstream;
    long emitted;
    final o2 parent;
    private static final long serialVersionUID = 0x783F9B81A81B45FFL;

    public FlowablePublishMulticast.MulticastSubscription(c c0, o2 o20) {
        super();
        this.downstream = c0;
        this.parent = o20;
    }

    @Override  // oe.d
    public void cancel() {
        if(this.getAndSet(0x8000000000000000L) != 0x8000000000000000L) {
            this.parent.h(this);
            this.parent.f();
        }
    }

    public boolean isCancelled() {
        return this.get() == 0x8000000000000000L;
    }

    @Override  // oe.d
    public void request(long v) {
        if(SubscriptionHelper.validate(v)) {
            io.reactivex.internal.util.c.addCancel(this, v);
            this.parent.f();
        }
    }
}


package io.reactivex.processors;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import oe.c;
import oe.d;

final class ReplayProcessor.ReplaySubscription extends AtomicInteger implements d {
    volatile boolean cancelled;
    final c downstream;
    long emitted;
    Object index;
    final AtomicLong requested;
    private static final long serialVersionUID = 0x679849349531B12L;
    final j state;

    public ReplayProcessor.ReplaySubscription(c c0, j j0) {
        super();
        this.downstream = c0;
        this.state = j0;
        this.requested = new AtomicLong();
    }

    @Override  // oe.d
    public void cancel() {
        if(!this.cancelled) {
            this.cancelled = true;
            this.state.e(this);
        }
    }

    @Override  // oe.d
    public void request(long v) {
        if(SubscriptionHelper.validate(v)) {
            io.reactivex.internal.util.c.add(this.requested, v);
            this.state.c.replay(this);
        }
    }
}


package io.reactivex.internal.operators.flowable;

import java.util.concurrent.atomic.AtomicLong;
import oe.c;
import oe.d;

final class FlowablePublishAlt.InnerSubscription extends AtomicLong implements d {
    final c downstream;
    long emitted;
    final FlowablePublishAlt.PublishConnection parent;
    private static final long serialVersionUID = 2845000326761540265L;

    public FlowablePublishAlt.InnerSubscription(c c0, FlowablePublishAlt.PublishConnection flowablePublishAlt$PublishConnection0) {
        super();
        this.downstream = c0;
        this.parent = flowablePublishAlt$PublishConnection0;
    }

    @Override  // oe.d
    public void cancel() {
        if(this.getAndSet(0x8000000000000000L) != 0x8000000000000000L) {
            this.parent.remove(this);
            this.parent.drain();
        }
    }

    public boolean isCancelled() {
        return this.get() == 0x8000000000000000L;
    }

    @Override  // oe.d
    public void request(long v) {
        io.reactivex.internal.util.c.addCancel(this, v);
        this.parent.drain();
    }
}


package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicLong;
import oe.c;
import oe.d;

final class FlowablePublish.InnerSubscriber extends AtomicLong implements d {
    final c child;
    long emitted;
    volatile FlowablePublish.PublishSubscriber parent;
    private static final long serialVersionUID = 0xC23093C4D18F2746L;

    public FlowablePublish.InnerSubscriber(c c0) {
        super();
        this.child = c0;
    }

    @Override  // oe.d
    public void cancel() {
        if(this.get() != 0x8000000000000000L && this.getAndSet(0x8000000000000000L) != 0x8000000000000000L) {
            FlowablePublish.PublishSubscriber flowablePublish$PublishSubscriber0 = this.parent;
            if(flowablePublish$PublishSubscriber0 != null) {
                flowablePublish$PublishSubscriber0.remove(this);
                flowablePublish$PublishSubscriber0.dispatch();
            }
        }
    }

    @Override  // oe.d
    public void request(long v) {
        if(SubscriptionHelper.validate(v)) {
            io.reactivex.internal.util.c.addCancel(this, v);
            FlowablePublish.PublishSubscriber flowablePublish$PublishSubscriber0 = this.parent;
            if(flowablePublish$PublishSubscriber0 != null) {
                flowablePublish$PublishSubscriber0.dispatch();
            }
        }
    }
}


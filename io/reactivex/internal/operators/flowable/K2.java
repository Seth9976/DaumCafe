package io.reactivex.internal.operators.flowable;

import java.util.concurrent.atomic.AtomicReference;
import oe.b;
import oe.c;

public final class k2 implements b {
    public final AtomicReference b;
    public final int c;

    public k2(AtomicReference atomicReference0, int v) {
        super();
        this.b = atomicReference0;
        this.c = v;
    }

    @Override  // oe.b
    public void subscribe(c c0) {
        FlowablePublish.PublishSubscriber flowablePublish$PublishSubscriber0;
        FlowablePublish.InnerSubscriber flowablePublish$InnerSubscriber0 = new FlowablePublish.InnerSubscriber(c0);
        c0.onSubscribe(flowablePublish$InnerSubscriber0);
        do {
            while(true) {
                flowablePublish$PublishSubscriber0 = (FlowablePublish.PublishSubscriber)this.b.get();
                if(flowablePublish$PublishSubscriber0 != null && !flowablePublish$PublishSubscriber0.isDisposed()) {
                    break;
                }
                FlowablePublish.PublishSubscriber flowablePublish$PublishSubscriber1 = new FlowablePublish.PublishSubscriber(this.b, this.c);
                AtomicReference atomicReference0 = this.b;
            label_6:
                if(atomicReference0.compareAndSet(flowablePublish$PublishSubscriber0, flowablePublish$PublishSubscriber1)) {
                    flowablePublish$PublishSubscriber0 = flowablePublish$PublishSubscriber1;
                    break;
                }
                if(atomicReference0.get() != flowablePublish$PublishSubscriber0) {
                    continue;
                }
                if(false) {
                    break;
                }
                goto label_6;
            }
        }
        while(!flowablePublish$PublishSubscriber0.add(flowablePublish$InnerSubscriber0));
        if(flowablePublish$InnerSubscriber0.get() == 0x8000000000000000L) {
            flowablePublish$PublishSubscriber0.remove(flowablePublish$InnerSubscriber0);
        }
        else {
            flowablePublish$InnerSubscriber0.parent = flowablePublish$PublishSubscriber0;
        }
        flowablePublish$PublishSubscriber0.dispatch();
    }
}


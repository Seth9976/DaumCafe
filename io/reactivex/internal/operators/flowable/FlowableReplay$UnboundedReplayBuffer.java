package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.util.NotificationLite;
import java.util.ArrayList;
import oe.c;

final class FlowableReplay.UnboundedReplayBuffer extends ArrayList implements H2 {
    private static final long serialVersionUID = 0x62057D556FA2A2D8L;
    volatile int size;

    public FlowableReplay.UnboundedReplayBuffer(int v) {
        super(v);
    }

    @Override  // io.reactivex.internal.operators.flowable.H2
    public void complete() {
        this.add(NotificationLite.complete());
        ++this.size;
    }

    @Override  // io.reactivex.internal.operators.flowable.H2
    public void error(Throwable throwable0) {
        this.add(NotificationLite.error(throwable0));
        ++this.size;
    }

    @Override  // io.reactivex.internal.operators.flowable.H2
    public void next(Object object0) {
        this.add(object0);
        ++this.size;
    }

    @Override  // io.reactivex.internal.operators.flowable.H2
    public void replay(FlowableReplay.InnerSubscription flowableReplay$InnerSubscription0) {
        __monitor_enter(flowableReplay$InnerSubscription0);
        if(flowableReplay$InnerSubscription0.emitting) {
            flowableReplay$InnerSubscription0.missed = true;
            __monitor_exit(flowableReplay$InnerSubscription0);
            return;
        }
        flowableReplay$InnerSubscription0.emitting = true;
        __monitor_exit(flowableReplay$InnerSubscription0);
        c c0 = flowableReplay$InnerSubscription0.child;
        while(true) {
            if(flowableReplay$InnerSubscription0.isDisposed()) {
                return;
            }
            int v = this.size;
            Integer integer0 = (Integer)flowableReplay$InnerSubscription0.index();
            int v1 = integer0 == null ? 0 : ((int)integer0);
            long v2 = flowableReplay$InnerSubscription0.get();
            long v3 = v2;
            long v4;
            for(v4 = 0L; v3 != 0L && v1 < v; ++v4) {
                Object object0 = this.get(v1);
                try {
                    if(NotificationLite.accept(object0, c0)) {
                        return;
                    }
                }
                catch(Throwable throwable0) {
                    io.reactivex.exceptions.c.throwIfFatal(throwable0);
                    flowableReplay$InnerSubscription0.dispose();
                    if(!NotificationLite.isError(object0) && !NotificationLite.isComplete(object0)) {
                        c0.onError(throwable0);
                    }
                    return;
                }
                if(flowableReplay$InnerSubscription0.isDisposed()) {
                    return;
                }
                ++v1;
                --v3;
            }
            if(v4 != 0L) {
                flowableReplay$InnerSubscription0.index = v1;
                if(v2 != 0x7FFFFFFFFFFFFFFFL) {
                    flowableReplay$InnerSubscription0.produced(v4);
                }
            }
            __monitor_enter(flowableReplay$InnerSubscription0);
            if(!flowableReplay$InnerSubscription0.missed) {
                flowableReplay$InnerSubscription0.emitting = false;
                __monitor_exit(flowableReplay$InnerSubscription0);
                return;
            }
            flowableReplay$InnerSubscription0.missed = false;
            __monitor_exit(flowableReplay$InnerSubscription0);
        }
    }
}


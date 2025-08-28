package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicInteger;
import oe.b;
import oe.c;
import oe.d;

public final class n implements d {
    public final c b;
    public final FlowableAmb.AmbInnerSubscriber[] c;
    public final AtomicInteger d;

    public n(c c0, int v) {
        super();
        this.d = new AtomicInteger();
        this.b = c0;
        this.c = new FlowableAmb.AmbInnerSubscriber[v];
    }

    @Override  // oe.d
    public void cancel() {
        AtomicInteger atomicInteger0 = this.d;
        if(atomicInteger0.get() != -1) {
            atomicInteger0.lazySet(-1);
            FlowableAmb.AmbInnerSubscriber[] arr_flowableAmb$AmbInnerSubscriber = this.c;
            for(int v = 0; v < arr_flowableAmb$AmbInnerSubscriber.length; ++v) {
                arr_flowableAmb$AmbInnerSubscriber[v].cancel();
            }
        }
    }

    @Override  // oe.d
    public void request(long v) {
        if(SubscriptionHelper.validate(v)) {
            int v1 = this.d.get();
            FlowableAmb.AmbInnerSubscriber[] arr_flowableAmb$AmbInnerSubscriber = this.c;
            if(v1 > 0) {
                arr_flowableAmb$AmbInnerSubscriber[v1 - 1].request(v);
                return;
            }
            if(v1 == 0) {
                for(int v2 = 0; v2 < arr_flowableAmb$AmbInnerSubscriber.length; ++v2) {
                    arr_flowableAmb$AmbInnerSubscriber[v2].request(v);
                }
            }
        }
    }

    public void subscribe(b[] arr_b) {
        c c0;
        FlowableAmb.AmbInnerSubscriber[] arr_flowableAmb$AmbInnerSubscriber = this.c;
        for(int v1 = 0; true; ++v1) {
            c0 = this.b;
            if(v1 >= arr_flowableAmb$AmbInnerSubscriber.length) {
                break;
            }
            arr_flowableAmb$AmbInnerSubscriber[v1] = new FlowableAmb.AmbInnerSubscriber(this, v1 + 1, c0);
        }
        AtomicInteger atomicInteger0 = this.d;
        atomicInteger0.lazySet(0);
        c0.onSubscribe(this);
        for(int v = 0; v < arr_flowableAmb$AmbInnerSubscriber.length && atomicInteger0.get() == 0; ++v) {
            arr_b[v].subscribe(arr_flowableAmb$AmbInnerSubscriber[v]);
        }
    }

    public boolean win(int v) {
        if(this.d.get() == 0 && this.d.compareAndSet(0, v)) {
            FlowableAmb.AmbInnerSubscriber[] arr_flowableAmb$AmbInnerSubscriber = this.c;
            for(int v1 = 0; v1 < arr_flowableAmb$AmbInnerSubscriber.length; ++v1) {
                if(v1 + 1 != v) {
                    arr_flowableAmb$AmbInnerSubscriber[v1].cancel();
                }
            }
            return true;
        }
        return false;
    }
}


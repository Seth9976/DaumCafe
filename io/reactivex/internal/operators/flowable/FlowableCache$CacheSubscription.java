package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import oe.c;
import oe.d;

final class FlowableCache.CacheSubscription extends AtomicInteger implements d {
    final c downstream;
    long index;
    I node;
    int offset;
    final J parent;
    final AtomicLong requested;
    private static final long serialVersionUID = 0x5DF4BA2BA2D80AFAL;

    public FlowableCache.CacheSubscription(c c0, J j0) {
        super();
        this.downstream = c0;
        this.parent = j0;
        this.node = j0.h;
        this.requested = new AtomicLong();
    }

    @Override  // oe.d
    public void cancel() {
        FlowableCache.CacheSubscription[] arr_flowableCache$CacheSubscription1;
        if(this.requested.getAndSet(0x8000000000000000L) != 0x8000000000000000L) {
            J j0 = this.parent;
            while(true) {
                AtomicReference atomicReference0 = j0.f;
                FlowableCache.CacheSubscription[] arr_flowableCache$CacheSubscription = (FlowableCache.CacheSubscription[])atomicReference0.get();
                int v = arr_flowableCache$CacheSubscription.length;
                if(v == 0) {
                    break;
                }
                int v1 = 0;
                while(true) {
                    if(v1 < v) {
                        if(arr_flowableCache$CacheSubscription[v1] == this) {
                            break;
                        }
                        else {
                            ++v1;
                            continue;
                        }
                    }
                    v1 = -1;
                    break;
                }
                if(v1 >= 0) {
                    if(v == 1) {
                        arr_flowableCache$CacheSubscription1 = J.m;
                    }
                    else {
                        FlowableCache.CacheSubscription[] arr_flowableCache$CacheSubscription2 = new FlowableCache.CacheSubscription[v - 1];
                        System.arraycopy(arr_flowableCache$CacheSubscription, 0, arr_flowableCache$CacheSubscription2, 0, v1);
                        System.arraycopy(arr_flowableCache$CacheSubscription, v1 + 1, arr_flowableCache$CacheSubscription2, v1, v - v1 - 1);
                        arr_flowableCache$CacheSubscription1 = arr_flowableCache$CacheSubscription2;
                    }
                label_21:
                    if(!atomicReference0.compareAndSet(arr_flowableCache$CacheSubscription, arr_flowableCache$CacheSubscription1)) {
                        if(atomicReference0.get() != arr_flowableCache$CacheSubscription) {
                            continue;
                        }
                        if(false) {
                            break;
                        }
                        goto label_21;
                    }
                }
                break;
            }
        }
    }

    @Override  // oe.d
    public void request(long v) {
        if(SubscriptionHelper.validate(v)) {
            io.reactivex.internal.util.c.addCancel(this.requested, v);
            this.parent.e(this);
        }
    }
}


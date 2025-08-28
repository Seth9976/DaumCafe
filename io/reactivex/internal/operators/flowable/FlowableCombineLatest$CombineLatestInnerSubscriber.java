package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicReference;
import oe.d;
import v7.o;

final class FlowableCombineLatest.CombineLatestInnerSubscriber extends AtomicReference implements o {
    final int index;
    final int limit;
    final FlowableCombineLatest.CombineLatestCoordinator parent;
    final int prefetch;
    int produced;
    private static final long serialVersionUID = -8730235182291002949L;

    public FlowableCombineLatest.CombineLatestInnerSubscriber(FlowableCombineLatest.CombineLatestCoordinator flowableCombineLatest$CombineLatestCoordinator0, int v, int v1) {
        super();
        this.parent = flowableCombineLatest$CombineLatestCoordinator0;
        this.index = v;
        this.prefetch = v1;
        this.limit = v1 - (v1 >> 2);
    }

    public void cancel() {
        SubscriptionHelper.cancel(this);
    }

    @Override  // v7.o
    public void onComplete() {
        this.parent.innerComplete(this.index);
    }

    @Override  // v7.o
    public void onError(Throwable throwable0) {
        this.parent.innerError(this.index, throwable0);
    }

    @Override  // v7.o
    public void onNext(Object object0) {
        this.parent.innerValue(this.index, object0);
    }

    @Override  // v7.o
    public void onSubscribe(d d0) {
        SubscriptionHelper.setOnce(this, d0, ((long)this.prefetch));
    }

    public void requestOne() {
        int v = this.produced + 1;
        if(v == this.limit) {
            this.produced = 0;
            ((d)this.get()).request(((long)v));
            return;
        }
        this.produced = v;
    }
}


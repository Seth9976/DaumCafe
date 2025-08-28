package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.SubscriptionArbiter;
import oe.d;
import v7.o;

final class FlowableConcatMap.ConcatMapInner extends SubscriptionArbiter implements o {
    final S parent;
    long produced;
    private static final long serialVersionUID = 0xC75368D015D6D3DL;

    public FlowableConcatMap.ConcatMapInner(S s0) {
        super(false);
        this.parent = s0;
    }

    @Override  // v7.o
    public void onComplete() {
        long v = this.produced;
        if(v != 0L) {
            this.produced = 0L;
            this.produced(v);
        }
        this.parent.innerComplete();
    }

    @Override  // v7.o
    public void onError(Throwable throwable0) {
        long v = this.produced;
        if(v != 0L) {
            this.produced = 0L;
            this.produced(v);
        }
        this.parent.innerError(throwable0);
    }

    @Override  // v7.o
    public void onNext(Object object0) {
        ++this.produced;
        this.parent.innerNext(object0);
    }

    @Override  // v7.o
    public void onSubscribe(d d0) {
        this.setSubscription(d0);
    }
}


package io.reactivex.internal.operators.flowable;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicReference;
import oe.d;
import v7.o;

final class FlowableWithLatestFromMany.WithLatestInnerSubscriber extends AtomicReference implements o {
    boolean hasValue;
    final int index;
    final FlowableWithLatestFromMany.WithLatestFromSubscriber parent;
    private static final long serialVersionUID = 0x2D3210DE62C61A18L;

    public FlowableWithLatestFromMany.WithLatestInnerSubscriber(FlowableWithLatestFromMany.WithLatestFromSubscriber flowableWithLatestFromMany$WithLatestFromSubscriber0, int v) {
        super();
        this.parent = flowableWithLatestFromMany$WithLatestFromSubscriber0;
        this.index = v;
    }

    public void dispose() {
        SubscriptionHelper.cancel(this);
    }

    @Override  // v7.o
    public void onComplete() {
        this.parent.innerComplete(this.index, this.hasValue);
    }

    @Override  // v7.o
    public void onError(Throwable throwable0) {
        this.parent.innerError(this.index, throwable0);
    }

    @Override  // v7.o
    public void onNext(Object object0) {
        if(!this.hasValue) {
            this.hasValue = true;
        }
        this.parent.innerNext(this.index, object0);
    }

    @Override  // v7.o
    public void onSubscribe(d d0) {
        SubscriptionHelper.setOnce(this, d0, 0x7FFFFFFFFFFFFFFFL);
    }
}


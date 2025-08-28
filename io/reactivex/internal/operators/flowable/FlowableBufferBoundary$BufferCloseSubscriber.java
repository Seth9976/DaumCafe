package io.reactivex.internal.operators.flowable;

import F7.a;
import io.reactivex.disposables.b;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicReference;
import oe.d;
import v7.o;

final class FlowableBufferBoundary.BufferCloseSubscriber extends AtomicReference implements b, o {
    final long index;
    final FlowableBufferBoundary.BufferBoundarySubscriber parent;
    private static final long serialVersionUID = 0x8A0EBA2505783C5AL;

    public FlowableBufferBoundary.BufferCloseSubscriber(FlowableBufferBoundary.BufferBoundarySubscriber flowableBufferBoundary$BufferBoundarySubscriber0, long v) {
        super();
        this.parent = flowableBufferBoundary$BufferBoundarySubscriber0;
        this.index = v;
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        SubscriptionHelper.cancel(this);
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.get() == SubscriptionHelper.CANCELLED;
    }

    @Override  // v7.o
    public void onComplete() {
        Object object0 = this.get();
        SubscriptionHelper subscriptionHelper0 = SubscriptionHelper.CANCELLED;
        if(object0 != subscriptionHelper0) {
            this.lazySet(subscriptionHelper0);
            this.parent.close(this, this.index);
        }
    }

    @Override  // v7.o
    public void onError(Throwable throwable0) {
        Object object0 = this.get();
        SubscriptionHelper subscriptionHelper0 = SubscriptionHelper.CANCELLED;
        if(object0 != subscriptionHelper0) {
            this.lazySet(subscriptionHelper0);
            this.parent.boundaryError(this, throwable0);
            return;
        }
        a.onError(throwable0);
    }

    @Override  // v7.o
    public void onNext(Object object0) {
        d d0 = (d)this.get();
        SubscriptionHelper subscriptionHelper0 = SubscriptionHelper.CANCELLED;
        if(d0 != subscriptionHelper0) {
            this.lazySet(subscriptionHelper0);
            d0.cancel();
            this.parent.close(this, this.index);
        }
    }

    @Override  // v7.o
    public void onSubscribe(d d0) {
        SubscriptionHelper.setOnce(this, d0, 0x7FFFFFFFFFFFFFFFL);
    }
}


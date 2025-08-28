package io.reactivex.internal.operators.flowable;

import io.reactivex.disposables.b;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicReference;
import oe.d;
import v7.o;

final class FlowableGroupJoin.LeftRightSubscriber extends AtomicReference implements b, o {
    final boolean isLeft;
    final j1 parent;
    private static final long serialVersionUID = 0x1A24EC53E2780A15L;

    public FlowableGroupJoin.LeftRightSubscriber(j1 j10, boolean z) {
        super();
        this.parent = j10;
        this.isLeft = z;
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
        this.parent.innerComplete(this);
    }

    @Override  // v7.o
    public void onError(Throwable throwable0) {
        this.parent.innerError(throwable0);
    }

    @Override  // v7.o
    public void onNext(Object object0) {
        this.parent.innerValue(this.isLeft, object0);
    }

    @Override  // v7.o
    public void onSubscribe(d d0) {
        SubscriptionHelper.setOnce(this, d0, 0x7FFFFFFFFFFFFFFFL);
    }
}


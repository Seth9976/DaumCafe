package io.reactivex.internal.operators.single;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import oe.d;
import v7.o;

final class SingleTakeUntil.TakeUntilOtherSubscriber extends AtomicReference implements o {
    final SingleTakeUntil.TakeUntilMainObserver parent;
    private static final long serialVersionUID = 0x47BF9F723CBF4EC5L;

    public SingleTakeUntil.TakeUntilOtherSubscriber(SingleTakeUntil.TakeUntilMainObserver singleTakeUntil$TakeUntilMainObserver0) {
        super();
        this.parent = singleTakeUntil$TakeUntilMainObserver0;
    }

    public void dispose() {
        SubscriptionHelper.cancel(this);
    }

    @Override  // v7.o
    public void onComplete() {
        Object object0 = this.get();
        SubscriptionHelper subscriptionHelper0 = SubscriptionHelper.CANCELLED;
        if(object0 != subscriptionHelper0) {
            this.lazySet(subscriptionHelper0);
            CancellationException cancellationException0 = new CancellationException();
            this.parent.otherError(cancellationException0);
        }
    }

    @Override  // v7.o
    public void onError(Throwable throwable0) {
        this.parent.otherError(throwable0);
    }

    @Override  // v7.o
    public void onNext(Object object0) {
        if(SubscriptionHelper.cancel(this)) {
            CancellationException cancellationException0 = new CancellationException();
            this.parent.otherError(cancellationException0);
        }
    }

    @Override  // v7.o
    public void onSubscribe(d d0) {
        SubscriptionHelper.setOnce(this, d0, 0x7FFFFFFFFFFFFFFFL);
    }
}


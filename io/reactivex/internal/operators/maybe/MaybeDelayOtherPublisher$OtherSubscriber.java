package io.reactivex.internal.operators.maybe;

import io.reactivex.exceptions.CompositeException;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicReference;
import oe.d;
import v7.o;
import v7.t;

final class MaybeDelayOtherPublisher.OtherSubscriber extends AtomicReference implements o {
    final t downstream;
    Throwable error;
    private static final long serialVersionUID = -1215060610805418006L;
    Object value;

    public MaybeDelayOtherPublisher.OtherSubscriber(t t0) {
        super();
        this.downstream = t0;
    }

    @Override  // v7.o
    public void onComplete() {
        Throwable throwable0 = this.error;
        if(throwable0 != null) {
            this.downstream.onError(throwable0);
            return;
        }
        Object object0 = this.value;
        if(object0 != null) {
            this.downstream.onSuccess(object0);
            return;
        }
        this.downstream.onComplete();
    }

    @Override  // v7.o
    public void onError(Throwable throwable0) {
        Throwable throwable1 = this.error;
        if(throwable1 == null) {
            this.downstream.onError(throwable0);
            return;
        }
        CompositeException compositeException0 = new CompositeException(new Throwable[]{throwable1, throwable0});
        this.downstream.onError(compositeException0);
    }

    @Override  // v7.o
    public void onNext(Object object0) {
        d d0 = (d)this.get();
        SubscriptionHelper subscriptionHelper0 = SubscriptionHelper.CANCELLED;
        if(d0 != subscriptionHelper0) {
            this.lazySet(subscriptionHelper0);
            d0.cancel();
            this.onComplete();
        }
    }

    @Override  // v7.o
    public void onSubscribe(d d0) {
        SubscriptionHelper.setOnce(this, d0, 0x7FFFFFFFFFFFFFFFL);
    }
}


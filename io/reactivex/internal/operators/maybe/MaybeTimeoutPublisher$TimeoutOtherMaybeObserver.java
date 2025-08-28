package io.reactivex.internal.operators.maybe;

import io.reactivex.internal.subscriptions.SubscriptionHelper;
import java.util.concurrent.atomic.AtomicReference;
import oe.d;
import v7.o;

final class MaybeTimeoutPublisher.TimeoutOtherMaybeObserver extends AtomicReference implements o {
    final MaybeTimeoutPublisher.TimeoutMainMaybeObserver parent;
    private static final long serialVersionUID = 8663801314800248617L;

    public MaybeTimeoutPublisher.TimeoutOtherMaybeObserver(MaybeTimeoutPublisher.TimeoutMainMaybeObserver maybeTimeoutPublisher$TimeoutMainMaybeObserver0) {
        super();
        this.parent = maybeTimeoutPublisher$TimeoutMainMaybeObserver0;
    }

    @Override  // v7.o
    public void onComplete() {
        this.parent.otherComplete();
    }

    @Override  // v7.o
    public void onError(Throwable throwable0) {
        this.parent.otherError(throwable0);
    }

    @Override  // v7.o
    public void onNext(Object object0) {
        ((d)this.get()).cancel();
        this.parent.otherComplete();
    }

    @Override  // v7.o
    public void onSubscribe(d d0) {
        SubscriptionHelper.setOnce(this, d0, 0x7FFFFFFFFFFFFFFFL);
    }
}


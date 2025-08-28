package io.reactivex.internal.operators.maybe;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import java.util.concurrent.atomic.AtomicReference;
import v7.t;

final class MaybeDelaySubscriptionOtherPublisher.DelayMaybeObserver extends AtomicReference implements t {
    final t downstream;
    private static final long serialVersionUID = 706635022205076709L;

    public MaybeDelaySubscriptionOtherPublisher.DelayMaybeObserver(t t0) {
        super();
        this.downstream = t0;
    }

    @Override  // v7.t
    public void onComplete() {
        this.downstream.onComplete();
    }

    @Override  // v7.t
    public void onError(Throwable throwable0) {
        this.downstream.onError(throwable0);
    }

    @Override  // v7.t
    public void onSubscribe(b b0) {
        DisposableHelper.setOnce(this, b0);
    }

    @Override  // v7.t
    public void onSuccess(Object object0) {
        this.downstream.onSuccess(object0);
    }
}


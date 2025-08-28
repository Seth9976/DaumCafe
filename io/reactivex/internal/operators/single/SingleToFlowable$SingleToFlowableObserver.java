package io.reactivex.internal.operators.single;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import oe.c;
import v7.Q;

final class SingleToFlowable.SingleToFlowableObserver extends DeferredScalarSubscription implements Q {
    private static final long serialVersionUID = 0x29B22BEB2BA33C0L;
    b upstream;

    public SingleToFlowable.SingleToFlowableObserver(c c0) {
        super(c0);
    }

    @Override  // io.reactivex.internal.subscriptions.DeferredScalarSubscription
    public void cancel() {
        super.cancel();
        this.upstream.dispose();
    }

    @Override  // v7.Q
    public void onError(Throwable throwable0) {
        this.downstream.onError(throwable0);
    }

    @Override  // v7.Q
    public void onSubscribe(b b0) {
        if(DisposableHelper.validate(this.upstream, b0)) {
            this.upstream = b0;
            this.downstream.onSubscribe(this);
        }
    }

    @Override  // v7.Q
    public void onSuccess(Object object0) {
        this.complete(object0);
    }
}


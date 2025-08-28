package io.reactivex.internal.operators.maybe;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import oe.c;
import v7.t;

final class MaybeToFlowable.MaybeToFlowableSubscriber extends DeferredScalarSubscription implements t {
    private static final long serialVersionUID = 0x6984808A6F073B2AL;
    b upstream;

    public MaybeToFlowable.MaybeToFlowableSubscriber(c c0) {
        super(c0);
    }

    @Override  // io.reactivex.internal.subscriptions.DeferredScalarSubscription
    public void cancel() {
        super.cancel();
        this.upstream.dispose();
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
        if(DisposableHelper.validate(this.upstream, b0)) {
            this.upstream = b0;
            this.downstream.onSubscribe(this);
        }
    }

    @Override  // v7.t
    public void onSuccess(Object object0) {
        this.complete(object0);
    }
}


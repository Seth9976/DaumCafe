package io.reactivex.processors;

import io.reactivex.internal.subscriptions.DeferredScalarSubscription;
import oe.c;

final class AsyncProcessor.AsyncSubscription extends DeferredScalarSubscription {
    final a parent;
    private static final long serialVersionUID = 0x4E215678802BC8D0L;

    public AsyncProcessor.AsyncSubscription(c c0, a a0) {
        super(c0);
        this.parent = a0;
    }

    @Override  // io.reactivex.internal.subscriptions.DeferredScalarSubscription
    public void cancel() {
        if(this.tryCancel()) {
            this.parent.e(this);
        }
    }

    public void onComplete() {
        if(!this.isCancelled()) {
            this.downstream.onComplete();
        }
    }

    public void onError(Throwable throwable0) {
        if(this.isCancelled()) {
            F7.a.onError(throwable0);
            return;
        }
        this.downstream.onError(throwable0);
    }
}


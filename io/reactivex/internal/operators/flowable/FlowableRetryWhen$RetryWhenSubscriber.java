package io.reactivex.internal.operators.flowable;

import oe.c;
import oe.d;

final class FlowableRetryWhen.RetryWhenSubscriber extends FlowableRepeatWhen.WhenSourceSubscriber {
    private static final long serialVersionUID = -2680129890138081029L;

    public FlowableRetryWhen.RetryWhenSubscriber(c c0, io.reactivex.processors.c c1, d d0) {
        super(c0, c1, d0);
    }

    @Override  // io.reactivex.internal.operators.flowable.FlowableRepeatWhen$WhenSourceSubscriber
    public void onComplete() {
        this.receiver.cancel();
        this.downstream.onComplete();
    }

    @Override  // io.reactivex.internal.operators.flowable.FlowableRepeatWhen$WhenSourceSubscriber
    public void onError(Throwable throwable0) {
        this.again(throwable0);
    }
}


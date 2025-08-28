package io.reactivex.internal.operators.flowable;

import F7.a;
import io.reactivex.internal.subscribers.SinglePostCompleteSubscriber;
import oe.c;
import v7.y;

final class FlowableMaterialize.MaterializeSubscriber extends SinglePostCompleteSubscriber {
    private static final long serialVersionUID = 0xCC15EA83D30F5E22L;

    public FlowableMaterialize.MaterializeSubscriber(c c0) {
        super(c0);
    }

    @Override  // io.reactivex.internal.subscribers.SinglePostCompleteSubscriber
    public void onComplete() {
        this.complete(y.createOnComplete());
    }

    @Override  // io.reactivex.internal.subscribers.SinglePostCompleteSubscriber
    public void onDrop(Object object0) {
        this.onDrop(((y)object0));
    }

    public void onDrop(y y0) {
        if(y0.isOnError()) {
            a.onError(y0.getError());
        }
    }

    @Override  // io.reactivex.internal.subscribers.SinglePostCompleteSubscriber
    public void onError(Throwable throwable0) {
        this.complete(y.createOnError(throwable0));
    }

    @Override  // io.reactivex.internal.subscribers.SinglePostCompleteSubscriber
    public void onNext(Object object0) {
        ++this.produced;
        y y0 = y.createOnNext(object0);
        this.downstream.onNext(y0);
    }
}


package io.reactivex.internal.operators.flowable;

import oe.d;
import v7.o;

public final class k4 implements o {
    public final FlowableWithLatestFrom.WithLatestFromSubscriber b;

    public k4(FlowableWithLatestFrom.WithLatestFromSubscriber flowableWithLatestFrom$WithLatestFromSubscriber0) {
        super();
        this.b = flowableWithLatestFrom$WithLatestFromSubscriber0;
    }

    @Override  // v7.o
    public void onComplete() {
    }

    @Override  // v7.o
    public void onError(Throwable throwable0) {
        this.b.otherError(throwable0);
    }

    @Override  // v7.o
    public void onNext(Object object0) {
        this.b.lazySet(object0);
    }

    @Override  // v7.o
    public void onSubscribe(d d0) {
        if(this.b.setOther(d0)) {
            d0.request(0x7FFFFFFFFFFFFFFFL);
        }
    }
}


package io.reactivex.internal.operators.flowable;

import oe.c;
import z7.b;

public final class h1 extends b {
    public final FlowableGroupBy.State d;

    public h1(Object object0, FlowableGroupBy.State flowableGroupBy$State0) {
        super(object0);
        this.d = flowableGroupBy$State0;
    }

    public static h1 createWith(Object object0, int v, FlowableGroupBy.GroupBySubscriber flowableGroupBy$GroupBySubscriber0, boolean z) {
        return new h1(object0, new FlowableGroupBy.State(v, flowableGroupBy$GroupBySubscriber0, object0, z));
    }

    public void onComplete() {
        this.d.onComplete();
    }

    public void onError(Throwable throwable0) {
        this.d.onError(throwable0);
    }

    public void onNext(Object object0) {
        this.d.onNext(object0);
    }

    @Override  // v7.j
    public final void subscribeActual(c c0) {
        this.d.subscribe(c0);
    }
}


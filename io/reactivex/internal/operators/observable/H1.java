package io.reactivex.internal.operators.observable;

import D7.b;
import v7.H;

public final class h1 extends b {
    public final ObservableGroupBy.State c;

    public h1(Object object0, ObservableGroupBy.State observableGroupBy$State0) {
        super(object0);
        this.c = observableGroupBy$State0;
    }

    public static h1 createWith(Object object0, int v, ObservableGroupBy.GroupByObserver observableGroupBy$GroupByObserver0, boolean z) {
        return new h1(object0, new ObservableGroupBy.State(v, observableGroupBy$GroupByObserver0, object0, z));
    }

    public void onComplete() {
        this.c.onComplete();
    }

    public void onError(Throwable throwable0) {
        this.c.onError(throwable0);
    }

    public void onNext(Object object0) {
        this.c.onNext(object0);
    }

    @Override  // v7.A
    public final void subscribeActual(H h0) {
        this.c.subscribe(h0);
    }
}


package io.reactivex.internal.operators.observable;

import v7.F;
import v7.H;
import v7.M;

public final class l3 extends a {
    public final M c;

    public l3(F f0, M m0) {
        super(f0);
        this.c = m0;
    }

    @Override  // v7.A
    public void subscribeActual(H h0) {
        ObservableSubscribeOn.SubscribeOnObserver observableSubscribeOn$SubscribeOnObserver0 = new ObservableSubscribeOn.SubscribeOnObserver(h0);
        h0.onSubscribe(observableSubscribeOn$SubscribeOnObserver0);
        k3 k30 = new k3(this, observableSubscribeOn$SubscribeOnObserver0);
        observableSubscribeOn$SubscribeOnObserver0.setDisposable(this.c.scheduleDirect(k30));
    }
}


package io.reactivex.internal.operators.observable;

public final class k3 implements Runnable {
    public final ObservableSubscribeOn.SubscribeOnObserver b;
    public final l3 c;

    public k3(l3 l30, ObservableSubscribeOn.SubscribeOnObserver observableSubscribeOn$SubscribeOnObserver0) {
        super();
        this.c = l30;
        this.b = observableSubscribeOn$SubscribeOnObserver0;
    }

    @Override
    public void run() {
        this.c.b.subscribe(this.b);
    }
}


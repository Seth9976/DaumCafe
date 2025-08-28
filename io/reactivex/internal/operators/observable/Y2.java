package io.reactivex.internal.operators.observable;

import A7.g;
import io.reactivex.disposables.b;

public final class y2 implements g {
    public final ObserverResourceWrapper b;

    public y2(ObserverResourceWrapper observerResourceWrapper0) {
        super();
        this.b = observerResourceWrapper0;
    }

    public void accept(b b0) {
        this.b.setResource(b0);
    }

    @Override  // A7.g
    public void accept(Object object0) {
        this.accept(((b)object0));
    }
}


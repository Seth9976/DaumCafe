package io.reactivex.internal.operators.observable;

import io.reactivex.exceptions.c;
import v7.A;
import v7.D;
import v7.H;

public final class c0 extends A {
    public c0(D d0) {
        super();
    }

    @Override  // v7.A
    public final void subscribeActual(H h0) {
        ObservableCreate.CreateEmitter observableCreate$CreateEmitter0 = new ObservableCreate.CreateEmitter(h0);
        h0.onSubscribe(observableCreate$CreateEmitter0);
        try {
            throw null;
        }
        catch(Throwable throwable0) {
            c.throwIfFatal(throwable0);
            observableCreate$CreateEmitter0.onError(throwable0);
        }
    }
}


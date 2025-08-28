package io.reactivex.internal.operators.completable;

import io.reactivex.exceptions.c;
import v7.a;
import v7.d;
import v7.e;

public final class i extends a {
    public i(e e0) {
        super();
    }

    @Override  // v7.a
    public final void subscribeActual(d d0) {
        CompletableCreate.Emitter completableCreate$Emitter0 = new CompletableCreate.Emitter(d0);
        d0.onSubscribe(completableCreate$Emitter0);
        try {
            throw null;
        }
        catch(Throwable throwable0) {
            c.throwIfFatal(throwable0);
            completableCreate$Emitter0.onError(throwable0);
        }
    }
}


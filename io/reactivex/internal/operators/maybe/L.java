package io.reactivex.internal.operators.maybe;

import io.reactivex.exceptions.c;
import v7.q;
import v7.t;
import v7.u;

public final class l extends q {
    public l(u u0) {
        super();
    }

    @Override  // v7.q
    public final void subscribeActual(t t0) {
        MaybeCreate.Emitter maybeCreate$Emitter0 = new MaybeCreate.Emitter(t0);
        t0.onSubscribe(maybeCreate$Emitter0);
        try {
            throw null;
        }
        catch(Throwable throwable0) {
            c.throwIfFatal(throwable0);
            maybeCreate$Emitter0.onError(throwable0);
        }
    }
}


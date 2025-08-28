package io.reactivex.internal.operators.single;

import io.reactivex.exceptions.c;
import v7.N;
import v7.Q;
import v7.S;

public final class f extends N {
    public f(S s0) {
        super();
    }

    @Override  // v7.N
    public final void subscribeActual(Q q0) {
        SingleCreate.Emitter singleCreate$Emitter0 = new SingleCreate.Emitter(q0);
        q0.onSubscribe(singleCreate$Emitter0);
        try {
            throw null;
        }
        catch(Throwable throwable0) {
            c.throwIfFatal(throwable0);
            singleCreate$Emitter0.onError(throwable0);
        }
    }
}


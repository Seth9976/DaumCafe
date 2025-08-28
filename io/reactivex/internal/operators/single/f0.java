package io.reactivex.internal.operators.single;

import io.reactivex.exceptions.c;
import io.reactivex.internal.disposables.EmptyDisposable;
import v7.N;
import v7.Q;
import v7.T;
import v7.U;

public final class f0 extends N {
    public f0(U u0, T t0) {
        super();
    }

    @Override  // v7.N
    public final void subscribeActual(Q q0) {
        try {
            throw null;
        }
        catch(Throwable throwable0) {
            c.throwIfFatal(throwable0);
            EmptyDisposable.error(throwable0, q0);
        }
    }
}


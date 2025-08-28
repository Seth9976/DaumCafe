package io.reactivex.internal.operators.completable;

import io.reactivex.internal.disposables.EmptyDisposable;
import v7.a;
import v7.d;

public final class t extends a {
    public final Throwable b;

    public t(Throwable throwable0) {
        super();
        this.b = throwable0;
    }

    @Override  // v7.a
    public final void subscribeActual(d d0) {
        EmptyDisposable.error(this.b, d0);
    }
}

